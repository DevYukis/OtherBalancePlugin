package com.exemplo.plugin.commands;

import com.exemplo.plugin.Main;
import com.exemplo.plugin.currency.Currency;
import com.exemplo.plugin.currency.CurrencyManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AdminCurrencyCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;
    private String commandType; // "add", "remove", ou "set"

    public AdminCurrencyCommand(Main plugin, String commandType) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
        this.commandType = commandType;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        // Log do comando
        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().command(senderName, label, args);
        
        if (!sender.hasPermission("otherbalances.admin." + commandType)) {
            sender.sendMessage(getMessage("no-permission"));
            plugin.getCustomLogger().validation("PERMISSION", false, 
                senderName + " tentou usar comando admin sem permissão: " + commandType);
            return true;
        }

        if (args.length != 3) {
            sender.sendMessage(ChatColor.RED + "Uso: /ot" + commandType + " <moeda> <player> <quantia>");
            return true;
        }

        String currencyId = args[0];
        Player target = Bukkit.getPlayer(args[1]);
        
        if (target == null) {
            sender.sendMessage(getMessage("player-not-found"));
            plugin.getCustomLogger().validation("PLAYER_CHECK", false, 
                "Jogador " + args[1] + " não encontrado para comando admin");
            return true;
        }

        Currency currency = currencyManager.getCurrency(currencyId);
        
        if (currency == null) {
            String msg = getMessage("currency-not-found").replace("{currency}", currencyId);
            sender.sendMessage(msg);
            plugin.getCustomLogger().validation("CURRENCY_CHECK", false, 
                "Moeda " + currencyId + " não existe");
            return true;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[2]);
            if (amount <= 0) {
                sender.sendMessage(getMessage("invalid-amount"));
                return true;
            }
        } catch (NumberFormatException e) {
            sender.sendMessage(getMessage("invalid-amount"));
            return true;
        }

        String formattedAmount = currency.format(amount);

        if (commandType.equals("add")) {
            double oldBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
            currencyManager.addBalance(target.getUniqueId(), currencyId, amount);
            double newBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
            
            String msg = getMessage("admin-add")
                .replace("{amount}", formattedAmount)
                .replace("{currency}", currency.getDisplayName())
                .replace("{player}", target.getName());
            sender.sendMessage(msg);
            
            plugin.getCustomLogger().transaction("ADMIN_ADD", senderName, currencyId, amount, target.getName());
            plugin.getCustomLogger().info("ADMIN", senderName + " adicionou " + amount + " " + currencyId + 
                " para " + target.getName() + " (antes: " + oldBalance + ", depois: " + newBalance + ")");
                
        } else if (commandType.equals("remove")) {
            double oldBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
            
            if (currencyManager.removeBalance(target.getUniqueId(), currencyId, amount)) {
                double newBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
                
                String msg = getMessage("admin-remove")
                    .replace("{amount}", formattedAmount)
                    .replace("{currency}", currency.getDisplayName())
                    .replace("{player}", target.getName());
                sender.sendMessage(msg);
                
                plugin.getCustomLogger().transaction("ADMIN_REMOVE", senderName, currencyId, amount, target.getName());
                plugin.getCustomLogger().info("ADMIN", senderName + " removeu " + amount + " " + currencyId + 
                    " de " + target.getName() + " (antes: " + oldBalance + ", depois: " + newBalance + ")");
            } else {
                String msg = getMessage("insufficient-funds").replace("{currency}", currency.getDisplayName());
                sender.sendMessage(msg);
                plugin.getCustomLogger().validation("BALANCE_CHECK", false, 
                    target.getName() + " não tem " + amount + " " + currencyId + " para remover");
            }
            
        } else if (commandType.equals("set")) {
            double oldBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
            currencyManager.setBalance(target.getUniqueId(), currencyId, amount);
            
            String msg = getMessage("admin-set")
                .replace("{amount}", formattedAmount)
                .replace("{currency}", currency.getDisplayName())
                .replace("{player}", target.getName());
            sender.sendMessage(msg);
            
            plugin.getCustomLogger().transaction("ADMIN_SET", senderName, currencyId, amount, target.getName());
            plugin.getCustomLogger().info("ADMIN", senderName + " definiu " + amount + " " + currencyId + 
                " para " + target.getName() + " (antes: " + oldBalance + ")");
        }

        return true;
    }

    private String getMessage(String key) {
        String prefix = plugin.getConfig().getString("messages.prefix", "&8[&6OtherBalances&8]&r");
        String message = plugin.getConfig().getString("messages." + key, "&cMensagem não encontrada: " + key);
        return ChatColor.translateAlternateColorCodes('&', prefix + " " + message);
    }
}
