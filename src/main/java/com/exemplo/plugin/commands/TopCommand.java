package com.exemplo.plugin.commands;

import com.exemplo.plugin.Main;
import com.exemplo.plugin.currency.Currency;
import com.exemplo.plugin.currency.CurrencyManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.*;

public class TopCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;

    public TopCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().command(senderName, label, args);

        if (args.length < 1) {
            sender.sendMessage(ChatColor.RED + "Uso: /ottop <moeda> [quantidade]");
            sender.sendMessage(ChatColor.YELLOW + "Exemplo: /ottop coins 10");
            return true;
        }

        String currencyId = args[0].toLowerCase();
        int limit = 10;

        if (args.length >= 2) {
            try {
                limit = Integer.parseInt(args[1]);
                if (limit < 1) limit = 10;
                if (limit > 50) limit = 50;
            } catch (NumberFormatException e) {
                sender.sendMessage(ChatColor.RED + "Quantidade inválida! Usando padrão (10)");
            }
        }

        Currency currency = currencyManager.getCurrency(currencyId);
        if (currency == null) {
            sender.sendMessage(ChatColor.RED + "Moeda '" + currencyId + "' não encontrada!");
            return true;
        }

        // Obter ranking
        Map<UUID, Double> balances = currencyManager.getAllBalances(currencyId);
        
        if (balances.isEmpty()) {
            sender.sendMessage(ChatColor.YELLOW + "Nenhum jogador possui " + currency.getDisplayName() + " ainda!");
            return true;
        }

        // Ordenar por valor (Java 7 compatible)
        List<Map.Entry<UUID, Double>> sortedBalances = new ArrayList<Map.Entry<UUID, Double>>(balances.entrySet());
        Collections.sort(sortedBalances, new Comparator<Map.Entry<UUID, Double>>() {
            public int compare(Map.Entry<UUID, Double> a, Map.Entry<UUID, Double> b) {
                return Double.compare(b.getValue(), a.getValue());
            }
        });

        // Mostrar top
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "╔════════════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GOLD + "║  " + ChatColor.WHITE + "TOP " + limit + " - " + 
            currency.getDisplayName() + " " + currency.getSymbol() + ChatColor.GOLD);
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════════════╣");

        int position = 1;
        for (Map.Entry<UUID, Double> entry : sortedBalances) {
            if (position > limit) break;

            OfflinePlayer player = Bukkit.getOfflinePlayer(entry.getKey());
            String playerName = player.getName() != null ? player.getName() : "Desconhecido";
            double balance = entry.getValue();

            String medal = "";
            ChatColor color = ChatColor.WHITE;

            switch (position) {
                case 1:
                    medal = "🥇";
                    color = ChatColor.GOLD;
                    break;
                case 2:
                    medal = "🥈";
                    color = ChatColor.GRAY;
                    break;
                case 3:
                    medal = "🥉";
                    color = ChatColor.YELLOW;
                    break;
                default:
                    medal = position + "º";
                    color = ChatColor.WHITE;
            }

            sender.sendMessage(ChatColor.GOLD + "║ " + color + medal + " " + playerName + 
                ChatColor.GRAY + " - " + ChatColor.GREEN + currency.format(balance));

            position++;
        }

        sender.sendMessage(ChatColor.GOLD + "╚════════════════════════════════════════════════╝");
        sender.sendMessage("");

        plugin.getCustomLogger().info("TOP_RANKING", 
            senderName + " visualizou top " + limit + " de " + currencyId);

        return true;
    }
}
