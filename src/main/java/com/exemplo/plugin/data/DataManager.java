package com.exemplo.plugin.data;

import com.exemplo.plugin.Main;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DataManager {
    private Main plugin;
    private File dataFile;
    private FileConfiguration dataConfig;
    private Map<String, Map<String, Double>> balances; // UUID -> (Currency -> Balance)

    public DataManager(Main plugin) {
        this.plugin = plugin;
        this.balances = new HashMap<String, Map<String, Double>>();
        this.dataFile = new File(plugin.getDataFolder(), "data.yml");
        loadAll();
    }

    public void loadAll() {
        plugin.getCustomLogger().info("DATA", "Carregando dados dos jogadores...");
        
        if (!dataFile.exists()) {
            try {
                dataFile.getParentFile().mkdirs();
                dataFile.createNewFile();
                plugin.getCustomLogger().info("DATA", "Arquivo data.yml criado (primeira execução)");
            } catch (IOException e) {
                plugin.getLogger().severe("Erro ao criar arquivo de dados!");
                plugin.getCustomLogger().exception("DATA", "Falha ao criar data.yml", e);
                e.printStackTrace();
            }
        }

        dataConfig = YamlConfiguration.loadConfiguration(dataFile);
        balances.clear();

        int playerCount = 0;
        int totalBalances = 0;

        if (dataConfig.getConfigurationSection("players") != null) {
            for (String uuidString : dataConfig.getConfigurationSection("players").getKeys(false)) {
                Map<String, Double> playerBalances = new HashMap<String, Double>();
                
                if (dataConfig.getConfigurationSection("players." + uuidString) != null) {
                    for (String currency : dataConfig.getConfigurationSection("players." + uuidString).getKeys(false)) {
                        double balance = dataConfig.getDouble("players." + uuidString + "." + currency, 0.0);
                        playerBalances.put(currency, balance);
                        totalBalances++;
                    }
                }
                
                balances.put(uuidString, playerBalances);
                playerCount++;
            }
        }

        plugin.getCustomLogger().dataLoad("PLAYER_BALANCES", playerCount, true);
        plugin.getCustomLogger().info("DATA", "Carregados " + playerCount + " jogadores com " + totalBalances + " saldos");
    }

    public void saveAll() {
        plugin.getCustomLogger().debug("DATA", "Iniciando salvamento de dados...");
        dataConfig = new YamlConfiguration();

        int playerCount = 0;
        int totalBalances = 0;

        for (Map.Entry<String, Map<String, Double>> entry : balances.entrySet()) {
            String uuid = entry.getKey();
            Map<String, Double> playerBalances = entry.getValue();

            for (Map.Entry<String, Double> balanceEntry : playerBalances.entrySet()) {
                String currency = balanceEntry.getKey();
                double balance = balanceEntry.getValue();
                dataConfig.set("players." + uuid + "." + currency, balance);
                totalBalances++;
            }
            playerCount++;
        }

        try {
            dataConfig.save(dataFile);
            plugin.getCustomLogger().dataSave("PLAYER_BALANCES", playerCount, true);
            plugin.getCustomLogger().info("DATA", "Salvos " + playerCount + " jogadores com " + totalBalances + " saldos");
        } catch (IOException e) {
            plugin.getLogger().severe("Erro ao salvar dados!");
            plugin.getCustomLogger().exception("DATA", "Falha ao salvar data.yml", e);
            plugin.getCustomLogger().dataSave("PLAYER_BALANCES", 0, false);
            e.printStackTrace();
        }
    }

    public double getBalance(UUID playerId, String currency, double defaultBalance) {
        String uuid = playerId.toString();
        if (!balances.containsKey(uuid)) {
            balances.put(uuid, new HashMap<String, Double>());
        }

        Map<String, Double> playerBalances = balances.get(uuid);
        if (!playerBalances.containsKey(currency)) {
            playerBalances.put(currency, defaultBalance);
            return defaultBalance;
        }

        return playerBalances.get(currency);
    }

    public void setBalance(UUID playerId, String currency, double amount) {
        String uuid = playerId.toString();
        if (!balances.containsKey(uuid)) {
            balances.put(uuid, new HashMap<String, Double>());
        }

        balances.get(uuid).put(currency, amount);
    }

    public Map<UUID, Double> getAllBalances(String currency) {
        Map<UUID, Double> result = new HashMap<UUID, Double>();
        
        for (Map.Entry<String, Map<String, Double>> entry : balances.entrySet()) {
            String uuidString = entry.getKey();
            Map<String, Double> playerBalances = entry.getValue();
            
            if (playerBalances.containsKey(currency)) {
                try {
                    UUID uuid = UUID.fromString(uuidString);
                    result.put(uuid, playerBalances.get(currency));
                } catch (IllegalArgumentException e) {
                    plugin.getCustomLogger().warn("DATA", "UUID inválido encontrado: " + uuidString);
                }
            }
        }
        
        return result;
    }
}
