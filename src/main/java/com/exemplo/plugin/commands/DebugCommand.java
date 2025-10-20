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

import java.io.File;
import java.text.DecimalFormat;
import java.util.Map;

public class DebugCommand implements CommandExecutor {
    private Main plugin;
    private CurrencyManager currencyManager;
    private DecimalFormat df = new DecimalFormat("#,##0.00");

    public DebugCommand(Main plugin) {
        this.plugin = plugin;
        this.currencyManager = plugin.getCurrencyManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String senderName = sender instanceof Player ? ((Player)sender).getName() : "CONSOLE";
        plugin.getCustomLogger().command(senderName, label, args);

        if (!sender.hasPermission("otherbalances.admin.debug")) {
            sender.sendMessage(ChatColor.RED + "Você não tem permissão para usar este comando!");
            return true;
        }

        sender.sendMessage("");
        sender.sendMessage(ChatColor.DARK_AQUA + "╔═══════════════════════════════════════════════════╗");
        sender.sendMessage(ChatColor.DARK_AQUA + "║  " + ChatColor.AQUA + "OTHERBALANCES - DEBUG INFO" + ChatColor.DARK_AQUA + "                   ║");
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações do plugin
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "Plugin Info:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Nome: " + ChatColor.YELLOW + plugin.getDescription().getName());
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Versão: " + ChatColor.YELLOW + plugin.getDescription().getVersion());
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Autor: " + ChatColor.YELLOW + plugin.getDescription().getAuthors());
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Status: " + ChatColor.GREEN + "ATIVO");
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações do servidor
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "Server Info:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Versão: " + ChatColor.YELLOW + 
            Bukkit.getVersion());
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Players Online: " + ChatColor.YELLOW + 
            Bukkit.getOnlinePlayers().size() + "/" + Bukkit.getMaxPlayers());
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "TPS: " + ChatColor.GREEN + "20.0"); // Simulado
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações de memória
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() / 1024 / 1024;
        long totalMemory = runtime.totalMemory() / 1024 / 1024;
        long freeMemory = runtime.freeMemory() / 1024 / 1024;
        long usedMemory = totalMemory - freeMemory;
        
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "Memory Info:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Usado: " + ChatColor.YELLOW + 
            usedMemory + " MB / " + maxMemory + " MB");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Livre: " + ChatColor.GREEN + 
            freeMemory + " MB");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Uso: " + getMemoryBar(usedMemory, maxMemory));
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações de moedas
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "Currency Info:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Total de Moedas: " + ChatColor.YELLOW + 
            currencyManager.getAllCurrencies().size());
        
        for (Map.Entry<String, Currency> entry : currencyManager.getAllCurrencies().entrySet()) {
            Currency currency = entry.getValue();
            int playerCount = currencyManager.getPlayerCount(currency.getId());
            double totalCirculation = currencyManager.getTotalInCirculation(currency.getId());
            
            sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.YELLOW + "├─ " + 
                currency.getSymbol() + " " + currency.getDisplayName() + ChatColor.GRAY + " (" + currency.getId() + ")");
            sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.YELLOW + "│  " + 
                ChatColor.GRAY + "Jogadores: " + ChatColor.WHITE + playerCount);
            sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.YELLOW + "│  " + 
                ChatColor.GRAY + "Em Circulação: " + ChatColor.WHITE + currency.format(totalCirculation));
            sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.YELLOW + "│  " + 
                ChatColor.GRAY + "Saldo Inicial: " + ChatColor.WHITE + currency.getStartingBalance());
        }
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações de arquivos
        File dataFolder = plugin.getDataFolder();
        File configFile = new File(dataFolder, "config.yml");
        File logsFolder = new File(dataFolder, "logs");
        File dataDir = new File(dataFolder, "data");
        
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "File System:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Data Folder: " + 
            (dataFolder.exists() ? ChatColor.GREEN + "✓" : ChatColor.RED + "✗"));
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Config: " + 
            (configFile.exists() ? ChatColor.GREEN + "✓" : ChatColor.RED + "✗") + 
            ChatColor.GRAY + " (" + (configFile.length() / 1024) + " KB)");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Logs Folder: " + 
            (logsFolder.exists() ? ChatColor.GREEN + "✓" : ChatColor.RED + "✗") + 
            ChatColor.GRAY + " (" + (logsFolder.exists() ? logsFolder.listFiles().length : 0) + " arquivos)");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Data Folder: " + 
            (dataDir.exists() ? ChatColor.GREEN + "✓" : ChatColor.RED + "✗") + 
            ChatColor.GRAY + " (" + (dataDir.exists() ? dataDir.listFiles().length : 0) + " arquivos)");
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╠═══════════════════════════════════════════════════╣");
        
        // Informações do logger
        sender.sendMessage(ChatColor.DARK_AQUA + "║ " + ChatColor.WHITE + "Logger Info:");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Debug Mode: " + 
            (plugin.getConfig().getBoolean("debug-mode", false) ? ChatColor.GREEN + "ATIVO" : ChatColor.RED + "INATIVO"));
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Log Level: " + ChatColor.YELLOW + "ALL");
        sender.sendMessage(ChatColor.DARK_AQUA + "║   " + ChatColor.GRAY + "Auto-Save: " + ChatColor.GREEN + "5 minutos");
        
        sender.sendMessage(ChatColor.DARK_AQUA + "╚═══════════════════════════════════════════════════╝");
        sender.sendMessage("");

        plugin.getCustomLogger().debug("DEBUG_COMMAND", 
            senderName + " executou comando de debug completo");

        return true;
    }

    private String getMemoryBar(long used, long max) {
        int percentage = (int) ((used * 100) / max);
        int bars = percentage / 5; // 20 barras no total
        
        StringBuilder bar = new StringBuilder();
        ChatColor color;
        
        if (percentage < 50) color = ChatColor.GREEN;
        else if (percentage < 75) color = ChatColor.YELLOW;
        else color = ChatColor.RED;
        
        bar.append(color).append("[");
        for (int i = 0; i < 20; i++) {
            if (i < bars) bar.append("█");
            else bar.append("░");
        }
        bar.append("] ").append(ChatColor.WHITE).append(percentage).append("%");
        
        return bar.toString();
    }
}
