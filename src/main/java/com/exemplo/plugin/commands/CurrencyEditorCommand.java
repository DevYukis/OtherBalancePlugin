package com.exemplo.plugin.commands;

import com.exemplo.plugin.Main;
import com.exemplo.plugin.currency.Currency;
import com.exemplo.plugin.currency.CurrencyManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

public class CurrencyEditorCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;

    public CurrencyEditorCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().command(senderName, label, args);

        if (!sender.hasPermission("otherbalances.admin.currency")) {
            sender.sendMessage(ChatColor.RED + "Você não tem permissão para usar este comando!");
            plugin.getCustomLogger().validation("PERMISSION", false, 
                senderName + " tentou usar comando de edição de moeda sem permissão");
            return true;
        }

        if (args.length == 0) {
            showHelp(sender);
            return true;
        }

        String action = args[0].toLowerCase();

        switch (action) {
            case "create":
                return handleCreate(sender, args);
            case "edit":
                return handleEdit(sender, args);
            case "delete":
            case "remove":
                return handleDelete(sender, args);
            case "info":
                return handleInfo(sender, args);
            case "list":
                return handleList(sender);
            default:
                showHelp(sender);
                return true;
        }
    }

    private boolean handleCreate(CommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.sendMessage(ChatColor.RED + "Uso: /otcurrency create <id> <nome> <simbolo> [inicial]");
            sender.sendMessage(ChatColor.YELLOW + "Exemplo: /otcurrency create gems Gemas ✦ 1000");
            return true;
        }

        String id = args[1].toLowerCase();
        String name = args[2];
        String symbol = args[3];
        double initialBalance = args.length >= 5 ? parseDouble(args[4], 0.0) : 0.0;

        if (currencyManager.getCurrency(id) != null) {
            sender.sendMessage(ChatColor.RED + "Já existe uma moeda com o ID '" + id + "'!");
            return true;
        }

        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GREEN + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GREEN + "║  " + ChatColor.GOLD + "✓ MOEDA CRIADA COM SUCESSO!" + ChatColor.GREEN + "          ║");
        sender.sendMessage(ChatColor.GREEN + "╠════════════════════════════════════════╣");
        sender.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "ID: " + ChatColor.YELLOW + id + ChatColor.GREEN);
        sender.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "Nome: " + ChatColor.YELLOW + name + ChatColor.GREEN);
        sender.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "Símbolo: " + ChatColor.YELLOW + symbol + ChatColor.GREEN);
        sender.sendMessage(ChatColor.GREEN + "║ " + ChatColor.WHITE + "Saldo Inicial: " + ChatColor.YELLOW + initialBalance + ChatColor.GREEN);
        sender.sendMessage(ChatColor.GREEN + "╚════════════════════════════════════════╝");
        sender.sendMessage(ChatColor.GOLD + "⚠ Adicione manualmente no config.yml e use /othercoins reload");
        sender.sendMessage("");

        plugin.getCustomLogger().info("CURRENCY_EDITOR", 
            senderName + " criou nova moeda: " + id + " (" + name + ")");
        
        return true;
    }

    private boolean handleEdit(CommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.sendMessage(ChatColor.RED + "Uso: /otcurrency edit <id> <campo> <valor>");
            sender.sendMessage(ChatColor.YELLOW + "Campos: name, symbol, initial");
            sender.sendMessage(ChatColor.YELLOW + "Exemplo: /otcurrency edit coins symbol $");
            return true;
        }

        String id = args[1].toLowerCase();
        String field = args[2].toLowerCase();
        String value = args[3];

        Currency currency = currencyManager.getCurrency(id);
        if (currency == null) {
            sender.sendMessage(ChatColor.RED + "Moeda '" + id + "' não encontrada!");
            return true;
        }

        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        
        sender.sendMessage(ChatColor.GOLD + "⚠ Para editar moedas, modifique o config.yml e use /othercoins reload");
        sender.sendMessage(ChatColor.YELLOW + "Campo a editar: " + field + " → " + value);
        
        plugin.getCustomLogger().info("CURRENCY_EDITOR", 
            senderName + " tentou editar moeda " + id + " (campo: " + field + ")");

        return true;
    }

    private boolean handleDelete(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Uso: /otcurrency delete <id>");
            return true;
        }

        String id = args[1].toLowerCase();
        Currency currency = currencyManager.getCurrency(id);

        if (currency == null) {
            sender.sendMessage(ChatColor.RED + "Moeda '" + id + "' não encontrada!");
            return true;
        }

        sender.sendMessage(ChatColor.RED + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.RED + "║  " + ChatColor.YELLOW + "⚠ ATENÇÃO - EXCLUSÃO DE MOEDA" + ChatColor.RED + "      ║");
        sender.sendMessage(ChatColor.RED + "╠════════════════════════════════════════╣");
        sender.sendMessage(ChatColor.RED + "║ " + ChatColor.WHITE + "Moeda: " + ChatColor.YELLOW + currency.getDisplayName());
        sender.sendMessage(ChatColor.RED + "║ " + ChatColor.WHITE + "ID: " + ChatColor.YELLOW + id);
        sender.sendMessage(ChatColor.RED + "╚════════════════════════════════════════╝");
        sender.sendMessage(ChatColor.GOLD + "Para deletar permanentemente:");
        sender.sendMessage(ChatColor.YELLOW + "1. Remova do config.yml");
        sender.sendMessage(ChatColor.YELLOW + "2. Use /othercoins reload");
        sender.sendMessage(ChatColor.YELLOW + "3. Delete o arquivo de dados se necessário");

        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().warn("CURRENCY_EDITOR", 
            senderName + " solicitou exclusão da moeda: " + id);

        return true;
    }

    private boolean handleInfo(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Uso: /otcurrency info <id>");
            return true;
        }

        String id = args[1].toLowerCase();
        Currency currency = currencyManager.getCurrency(id);

        if (currency == null) {
            sender.sendMessage(ChatColor.RED + "Moeda '" + id + "' não encontrada!");
            return true;
        }

        int totalPlayers = currencyManager.getPlayerCount(id);
        double totalInCirculation = currencyManager.getTotalInCirculation(id);

        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GOLD + "║  " + ChatColor.WHITE + "INFORMAÇÕES DA MOEDA" + ChatColor.GOLD + "              ║");
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════╣");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "ID: " + ChatColor.YELLOW + currency.getId());
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Nome: " + ChatColor.YELLOW + currency.getDisplayName());
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Símbolo: " + ChatColor.YELLOW + currency.getSymbol());
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Saldo Inicial: " + ChatColor.YELLOW + currency.getStartingBalance());
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════╣");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Jogadores: " + ChatColor.GREEN + totalPlayers);
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.WHITE + "Em Circulação: " + ChatColor.GREEN + currency.format(totalInCirculation));
        sender.sendMessage(ChatColor.GOLD + "╚════════════════════════════════════════╝");
        sender.sendMessage("");

        return true;
    }

    private boolean handleList(CommandSender sender) {
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GOLD + "║  " + ChatColor.WHITE + "MOEDAS DISPONÍVEIS" + ChatColor.GOLD + "                ║");
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════╣");

        for (Map.Entry<String, Currency> entry : currencyManager.getAllCurrencies().entrySet()) {
            Currency currency = entry.getValue();
            sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + currency.getSymbol() + " " + 
                ChatColor.WHITE + currency.getDisplayName() + 
                ChatColor.GRAY + " (" + currency.getId() + ")");
        }

        sender.sendMessage(ChatColor.GOLD + "╚════════════════════════════════════════╝");
        sender.sendMessage("");

        return true;
    }

    private void showHelp(CommandSender sender) {
        sender.sendMessage("");
        sender.sendMessage(ChatColor.GOLD + "╔════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.GOLD + "║  " + ChatColor.WHITE + "EDITOR DE MOEDAS" + ChatColor.GOLD + "                  ║");
        sender.sendMessage(ChatColor.GOLD + "╠════════════════════════════════════════╣");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + "/otcurrency create <id> <nome> <símbolo>");
        sender.sendMessage(ChatColor.GOLD + "║   " + ChatColor.GRAY + "Cria uma nova moeda");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + "/otcurrency edit <id> <campo> <valor>");
        sender.sendMessage(ChatColor.GOLD + "║   " + ChatColor.GRAY + "Edita uma moeda existente");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + "/otcurrency delete <id>");
        sender.sendMessage(ChatColor.GOLD + "║   " + ChatColor.GRAY + "Remove uma moeda");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + "/otcurrency info <id>");
        sender.sendMessage(ChatColor.GOLD + "║   " + ChatColor.GRAY + "Mostra informações da moeda");
        sender.sendMessage(ChatColor.GOLD + "║ " + ChatColor.YELLOW + "/otcurrency list");
        sender.sendMessage(ChatColor.GOLD + "║   " + ChatColor.GRAY + "Lista todas as moedas");
        sender.sendMessage(ChatColor.GOLD + "╚════════════════════════════════════════╝");
        sender.sendMessage("");
    }

    private double parseDouble(String str, double defaultValue) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
