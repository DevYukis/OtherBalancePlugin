package com.exemplo.plugin.currency;

import com.exemplo.plugin.Main;
import com.exemplo.plugin.data.DataManager;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class CurrencyManager {
    private Main plugin;
    private Map<String, Currency> currencies;
    private DataManager dataManager;

    public CurrencyManager(Main plugin) {
        this.plugin = plugin;
        this.currencies = new HashMap<String, Currency>();
        this.dataManager = new DataManager(plugin);
        loadCurrencies();
    }

    public void loadCurrencies() {
        plugin.getCustomLogger().info("CURRENCY", "Carregando moedas do config.yml...");
        currencies.clear();
        ConfigurationSection currenciesSection = plugin.getConfig().getConfigurationSection("currencies");
        
        if (currenciesSection == null) {
            plugin.getLogger().warning("Nenhuma moeda configurada!");
            plugin.getCustomLogger().warn("CURRENCY", "Seção 'currencies' não encontrada no config.yml");
            return;
        }

        int loaded = 0;
        int enabled = 0;
        
        for (String key : currenciesSection.getKeys(false)) {
            ConfigurationSection currencySection = currenciesSection.getConfigurationSection(key);
            
            boolean isEnabled = currencySection.getBoolean("enabled", true);
            String displayName = currencySection.getString("display-name", key);
            String symbol = currencySection.getString("symbol", "$");
            double startingBalance = currencySection.getDouble("starting-balance", 0);
            int decimalPlaces = currencySection.getInt("decimal-places", 2);

            Currency currency = new Currency(key, displayName, symbol, startingBalance, decimalPlaces, isEnabled);
            currencies.put(key.toLowerCase(), currency);
            
            plugin.getCustomLogger().debug("CURRENCY", "Moeda carregada: " + displayName + " (" + key + ") | " +
                "Símbolo: " + symbol + " | Inicial: " + startingBalance + " | Status: " + (isEnabled ? "Ativa" : "Desativada"));
            
            loaded++;
            if (isEnabled) enabled++;
        }
        
        plugin.getCustomLogger().info("CURRENCY", "Total de moedas carregadas: " + loaded + " (" + enabled + " ativas)");
    }

    public Currency getCurrency(String id) {
        return currencies.get(id.toLowerCase());
    }

    public Set<String> getCurrencyIds() {
        return currencies.keySet();
    }

    public Map<String, Currency> getAllCurrencies() {
        return currencies;
    }

    public double getBalance(UUID playerId, String currencyId) {
        Currency currency = getCurrency(currencyId);
        if (currency == null) return 0.0;
        
        return dataManager.getBalance(playerId, currencyId, currency.getStartingBalance());
    }

    public void setBalance(UUID playerId, String currencyId, double amount) {
        dataManager.setBalance(playerId, currencyId, amount);
    }

    public void addBalance(UUID playerId, String currencyId, double amount) {
        double current = getBalance(playerId, currencyId);
        setBalance(playerId, currencyId, current + amount);
    }

    public boolean removeBalance(UUID playerId, String currencyId, double amount) {
        double current = getBalance(playerId, currencyId);
        if (current < amount) {
            return false;
        }
        setBalance(playerId, currencyId, current - amount);
        return true;
    }

    public boolean hasBalance(UUID playerId, String currencyId, double amount) {
        return getBalance(playerId, currencyId) >= amount;
    }

    public void saveAll() {
        plugin.getCustomLogger().debug("DATA", "CurrencyManager solicitou salvamento de dados");
        dataManager.saveAll();
    }

    public void loadAll() {
        plugin.getCustomLogger().debug("DATA", "CurrencyManager solicitou carregamento de dados");
        dataManager.loadAll();
    }

    // Métodos adicionais para novos comandos
    
    public Map<UUID, Double> getAllBalances(String currencyId) {
        return dataManager.getAllBalances(currencyId);
    }

    public int getPlayerCount(String currencyId) {
        Map<UUID, Double> balances = getAllBalances(currencyId);
        return balances.size();
    }

    public double getTotalInCirculation(String currencyId) {
        Map<UUID, Double> balances = getAllBalances(currencyId);
        double total = 0.0;
        for (Double balance : balances.values()) {
            total += balance;
        }
        return total;
    }
}
