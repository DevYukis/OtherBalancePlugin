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

import java.util.Map;

public class CurrencyCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;

    public CurrencyCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando só pode ser usado por jogadores!");
            plugin.getCustomLogger().validation("COMMAND", false, "Console tentou usar /otbal");
            return true;
        }

        Player player = (Player) sender;
        
        // Log do comando
        plugin.getCustomLogger().command(player.getName(), "otbal", args);

        // /otbal list
        if (args.length == 1 && args[0].equalsIgnoreCase("list")) {
            plugin.getCustomLogger().debug("BALANCE", player.getName() + " listou moedas");
            listCurrencies(player);
            return true;
        }

        // /otbal <moeda>
        if (args.length == 1) {
            String currencyId = args[0];
            plugin.getCustomLogger().debug("BALANCE", player.getName() + " verificou saldo de " + currencyId);
            showBalance(player, player, currencyId);
            return true;
        }

        // /otbal <moeda> <player>
        if (args.length == 2) {
            String currencyId = args[0];
            Player target = Bukkit.getPlayer(args[1]);
            
            if (target == null) {
                player.sendMessage(getMessage("player-not-found"));
                plugin.getCustomLogger().validation("PLAYER_CHECK", false, "Jogador " + args[1] + " não encontrado");
                return true;
            }

            plugin.getCustomLogger().debug("BALANCE", player.getName() + " verificou saldo de " + target.getName() + " (" + currencyId + ")");
            showBalance(player, target, currencyId);
            return true;
        }

        player.sendMessage(ChatColor.RED + "Uso: /otbal <moeda> [player] ou /otbal list");
        return true;
    }

    private void listCurrencies(Player player) {
        player.sendMessage("");
        player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8&m━━━━━━━━━&r &6&l⛃ Suas Moedas &8&m━━━━━━━━━"));
        player.sendMessage("");
        
        int count = 0;
        for (Map.Entry<String, Currency> entry : currencyManager.getAllCurrencies().entrySet()) {
            Currency currency = entry.getValue();
            if (currency.isEnabled()) {
                double balance = currencyManager.getBalance(player.getUniqueId(), currency.getId());
                String formatted = currency.format(balance);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', 
                    "  &e● &6" + currency.getDisplayName() + " &8(&7" + currency.getId() + "&8) &8» &a" + formatted));
                count++;
            }
        }
        
        if (count == 0) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "  &7Nenhuma moeda disponível"));
        }
        
        player.sendMessage("");
        player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        player.sendMessage("");
        
        plugin.getCustomLogger().info("BALANCE", player.getName() + " listou " + count + " moedas");
    }

    private void showBalance(Player sender, Player target, String currencyId) {
        Currency currency = currencyManager.getCurrency(currencyId);
        
        if (currency == null) {
            String msg = getMessage("currency-not-found").replace("{currency}", currencyId);
            sender.sendMessage(msg);
            plugin.getCustomLogger().validation("CURRENCY_CHECK", false, "Moeda " + currencyId + " não existe");
            return;
        }

        if (!currency.isEnabled()) {
            String msg = getMessage("currency-disabled").replace("{currency}", currency.getDisplayName());
            sender.sendMessage(msg);
            plugin.getCustomLogger().validation("CURRENCY_CHECK", false, "Moeda " + currencyId + " está desabilitada");
            return;
        }

        double balance = currencyManager.getBalance(target.getUniqueId(), currencyId);
        String formatted = currency.format(balance);

        if (sender.equals(target)) {
            String msg = getMessage("balance-self")
                .replace("{amount}", formatted)
                .replace("{currency}", currency.getDisplayName());
            sender.sendMessage(msg);
            plugin.getCustomLogger().validation("BALANCE_CHECK", true, sender.getName() + " tem " + balance + " de " + currencyId);
        } else {
            String msg = getMessage("balance-other")
                .replace("{player}", target.getName())
                .replace("{amount}", formatted)
                .replace("{currency}", currency.getDisplayName());
            sender.sendMessage(msg);
            plugin.getCustomLogger().validation("BALANCE_CHECK", true, target.getName() + " tem " + balance + " de " + currencyId);
        }
    }

    private String getMessage(String key) {
        String prefix = plugin.getConfig().getString("messages.prefix", "&8[&6OtherBalances&8]&r");
        String message = plugin.getConfig().getString("messages." + key, "&cMensagem não encontrada: " + key);
        return ChatColor.translateAlternateColorCodes('&', prefix + " " + message);
    }
}
