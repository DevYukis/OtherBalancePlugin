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

public class PayCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;

    public PayCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando só pode ser usado por jogadores!");
            plugin.getCustomLogger().validation("COMMAND", false, "Console tentou usar /otpay");
            return true;
        }

        Player player = (Player) sender;
        
        // Log do comando
        plugin.getCustomLogger().command(player.getName(), "otpay", args);

        if (args.length != 3) {
            player.sendMessage(ChatColor.RED + "Uso: /otpay <moeda> <player> <quantia>");
            return true;
        }

        String currencyId = args[0];
        Player target = Bukkit.getPlayer(args[1]);
        
        if (target == null) {
            player.sendMessage(getMessage("player-not-found"));
            plugin.getCustomLogger().validation("PLAYER_CHECK", false, "Jogador " + args[1] + " não encontrado para pagamento");
            return true;
        }

        if (target.equals(player)) {
            player.sendMessage(getMessage("cannot-pay-self"));
            plugin.getCustomLogger().validation("PAY_CHECK", false, player.getName() + " tentou pagar a si mesmo");
            return true;
        }

        Currency currency = currencyManager.getCurrency(currencyId);
        
        if (currency == null) {
            String msg = getMessage("currency-not-found").replace("{currency}", currencyId);
            player.sendMessage(msg);
            plugin.getCustomLogger().validation("CURRENCY_CHECK", false, "Moeda " + currencyId + " não existe");
            return true;
        }

        if (!currency.isEnabled()) {
            String msg = getMessage("currency-disabled").replace("{currency}", currency.getDisplayName());
            player.sendMessage(msg);
            plugin.getCustomLogger().validation("CURRENCY_CHECK", false, "Moeda " + currencyId + " está desabilitada");
            return true;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[2]);
            if (amount <= 0) {
                player.sendMessage(getMessage("invalid-amount"));
                return true;
            }
        } catch (NumberFormatException e) {
            player.sendMessage(getMessage("invalid-amount"));
            return true;
        }

        // Verificar se o jogador tem saldo suficiente
        if (!currencyManager.hasBalance(player.getUniqueId(), currencyId, amount)) {
            String msg = getMessage("insufficient-funds").replace("{currency}", currency.getDisplayName());
            player.sendMessage(msg);
            plugin.getCustomLogger().validation("BALANCE_CHECK", false, 
                player.getName() + " não tem " + amount + " de " + currencyId + " para pagar");
            return true;
        }
        
        plugin.getCustomLogger().debug("PAY", player.getName() + " tem saldo suficiente: " + 
            currencyManager.getBalance(player.getUniqueId(), currencyId));

        // Calcular taxa se habilitada
        boolean taxEnabled = plugin.getConfig().getBoolean("settings.enable-tax", false);
        double tax = 0;
        
        if (taxEnabled) {
            double taxPercentage = plugin.getConfig().getDouble("settings.tax-percentage", 5);
            tax = amount * (taxPercentage / 100.0);
        }

        double totalAmount = amount + tax;

        // Verificar se o jogador tem saldo suficiente incluindo a taxa
        if (!currencyManager.hasBalance(player.getUniqueId(), currencyId, totalAmount)) {
            String msg = getMessage("insufficient-funds").replace("{currency}", currency.getDisplayName());
            player.sendMessage(msg);
            plugin.getCustomLogger().validation("BALANCE_CHECK", false, 
                player.getName() + " não tem " + totalAmount + " de " + currencyId + " (com taxa)");
            return true;
        }

        // Realizar a transferência
        plugin.getCustomLogger().info("TRANSACTION", "Iniciando transferência: " + player.getName() + " -> " + 
            target.getName() + " | " + amount + " " + currencyId + (tax > 0 ? " (taxa: " + tax + ")" : ""));
        
        currencyManager.removeBalance(player.getUniqueId(), currencyId, totalAmount);
        currencyManager.addBalance(target.getUniqueId(), currencyId, amount);
        
        // Log da transação
        plugin.getCustomLogger().transaction("PAY", player.getName(), currencyId, amount, target.getName());
        
        if (tax > 0) {
            plugin.getCustomLogger().transaction("TAX", player.getName(), currencyId, tax, "SERVER");
        }

        // Mensagens
        String formattedAmount = currency.format(amount);
        
        String msgSent = getMessage("pay-sent")
            .replace("{amount}", formattedAmount)
            .replace("{currency}", currency.getDisplayName())
            .replace("{player}", target.getName());
        player.sendMessage(msgSent);

        if (tax > 0) {
            String formattedTax = currency.format(tax);
            String msgTax = getMessage("pay-tax")
                .replace("{tax}", formattedTax)
                .replace("{currency}", currency.getDisplayName());
            player.sendMessage(msgTax);
        }

        String msgReceived = getMessage("pay-received")
            .replace("{amount}", formattedAmount)
            .replace("{currency}", currency.getDisplayName())
            .replace("{player}", player.getName());
        target.sendMessage(msgReceived);

        return true;
    }

    private String getMessage(String key) {
        String prefix = plugin.getConfig().getString("messages.prefix", "&8[&6OtherBalances&8]&r");
        String message = plugin.getConfig().getString("messages." + key, "&cMensagem não encontrada: " + key);
        return ChatColor.translateAlternateColorCodes('&', prefix + " " + message);
    }
}
