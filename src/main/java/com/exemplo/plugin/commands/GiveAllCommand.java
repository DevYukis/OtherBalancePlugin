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

public class GiveAllCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;

    public GiveAllCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().command(senderName, label, args);

        if (!sender.hasPermission("otherbalances.admin.giveall")) {
            sender.sendMessage(ChatColor.RED + "Você não tem permissão para usar este comando!");
            plugin.getCustomLogger().validation("PERMISSION", false, 
                senderName + " tentou usar /otgive sem permissão");
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Uso: /otgive <moeda> <quantia>");
            sender.sendMessage(ChatColor.YELLOW + "Exemplo: /otgive coins 1000");
            sender.sendMessage(ChatColor.GRAY + "Este comando dá a quantia para TODOS os jogadores online");
            return true;
        }

        String currencyId = args[0].toLowerCase();
        Currency currency = currencyManager.getCurrency(currencyId);

        if (currency == null) {
            sender.sendMessage(ChatColor.RED + "Moeda '" + currencyId + "' não encontrada!");
            return true;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[1]);
            if (amount <= 0) {
                sender.sendMessage(ChatColor.RED + "A quantia deve ser maior que zero!");
                return true;
            }
        } catch (NumberFormatException e) {
            sender.sendMessage(ChatColor.RED + "Quantia inválida!");
            return true;
        }

        int playersAffected = 0;
        String formattedAmount = currency.format(amount);

        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GOLD + "║  " + ChatColor.GREEN + "DISTRIBUIÇÃO EM MASSA" + ChatColor.GOLD + "             ║");
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════╣");

        for (Player target : Bukkit.getOnlinePlayers()) {
            double oldBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);
            currencyManager.addBalance(target.getUniqueId(), currencyId, amount);
            double newBalance = currencyManager.getBalance(target.getUniqueId(), currencyId);

            // Notificar o jogador
            target.sendMessage("");
            target.sendMessage(ChatColor.GREEN + "╔════════════════════════════════════════╗");
            target.sendMessage(ChatColor.GREEN + "║  " + ChatColor.GOLD + "✦ VOCÊ RECEBEU " + currency.getDisplayName().toUpperCase() + "!" + ChatColor.GREEN);
            target.sendMessage(ChatColor.GREEN + "╠════════════════════════════════════════╣");
            target.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "Quantia: " + ChatColor.YELLOW + formattedAmount);
            target.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "Novo saldo: " + ChatColor.GOLD + currency.format(newBalance));
            target.sendMessage(ChatColor.GREEN + "╚════════════════════════════════════════╝");
            target.sendMessage("");

            playersAffected++;

            plugin.getCustomLogger().transaction("GIVE_ALL", target.getName(), currencyId, amount, senderName);
        }

        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Moeda: " + ChatColor.YELLOW + currency.getDisplayName());
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Quantia: " + ChatColor.YELLOW + formattedAmount);
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Jogadores: " + ChatColor.GREEN + playersAffected);
        sender.sendMessage(ChatColor.GOLD + "╚════════════════════════════════════════╝");
        sender.sendMessage("");

        plugin.getCustomLogger().info("GIVE_ALL", 
            senderName + " distribuiu " + formattedAmount + " para " + playersAffected + " jogadores");

        return true;
    }
}
