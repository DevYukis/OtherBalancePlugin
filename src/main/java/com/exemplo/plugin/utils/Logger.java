package com.exemplo.plugin.utils;

import com.exemplo.plugin.Main;
import org.bukkit.ChatColor;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private Main plugin;
    private File logFile;
    private boolean debugMode;
    private SimpleDateFormat dateFormat;

    public Logger(Main plugin) {
        this.plugin = plugin;
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.debugMode = false;
        setupLogFile();
    }

    private void setupLogFile() {
        File logsFolder = new File(plugin.getDataFolder(), "logs");
        if (!logsFolder.exists()) {
            logsFolder.mkdirs();
        }

        String fileName = new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + ".log";
        logFile = new File(logsFolder, fileName);

        if (!logFile.exists()) {
            try {
                logFile.createNewFile();
                writeToFile("=== Nova sessão de log iniciada ===");
            } catch (IOException e) {
                plugin.getLogger().severe("Erro ao criar arquivo de log!");
                e.printStackTrace();
            }
        }
    }

    public void setDebugMode(boolean enabled) {
        this.debugMode = enabled;
        if (enabled) {
            info("DEBUG", "Modo debug ATIVADO");
        } else {
            info("DEBUG", "Modo debug DESATIVADO");
        }
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    // Log de informação
    public void info(String category, String message) {
        String logMessage = "[INFO] [" + category + "] " + message;
        plugin.getLogger().info(logMessage);
        writeToFile(logMessage);
    }

    // Log de aviso
    public void warn(String category, String message) {
        String logMessage = "[WARN] [" + category + "] " + message;
        plugin.getLogger().warning(logMessage);
        writeToFile(logMessage);
    }

    // Log de erro
    public void error(String category, String message) {
        String logMessage = "[ERROR] [" + category + "] " + message;
        plugin.getLogger().severe(logMessage);
        writeToFile(logMessage);
    }

    // Log de debug (só aparece se debug estiver ativo)
    public void debug(String category, String message) {
        if (debugMode) {
            String logMessage = "[DEBUG] [" + category + "] " + message;
            plugin.getLogger().info(ChatColor.GRAY + logMessage);
            writeToFile(logMessage);
        }
    }

    // Log de transação
    public void transaction(String type, String player, String currency, double amount, String target) {
        String logMessage = String.format("[TRANSACTION] %s | Player: %s | Currency: %s | Amount: %.2f | Target: %s",
                type, player, currency, amount, target != null ? target : "N/A");
        plugin.getLogger().info(logMessage);
        writeToFile(logMessage);
    }

    // Log de comando executado
    public void command(String player, String command, String[] args) {
        StringBuilder argsList = new StringBuilder();
        for (String arg : args) {
            argsList.append(arg).append(" ");
        }
        String logMessage = String.format("[COMMAND] Player: %s | Command: %s | Args: %s",
                player, command, argsList.toString().trim());
        debug("COMMAND", logMessage);
        writeToFile(logMessage);
    }

    // Log de validação
    public void validation(String type, boolean success, String details) {
        String status = success ? "SUCCESS" : "FAILED";
        String logMessage = String.format("[VALIDATION] Type: %s | Status: %s | Details: %s",
                type, status, details);
        debug("VALIDATION", logMessage);
        writeToFile(logMessage);
    }

    // Log de carregamento de dados
    public void dataLoad(String type, int count, boolean success) {
        String status = success ? "SUCCESS" : "FAILED";
        String logMessage = String.format("[DATA_LOAD] Type: %s | Count: %d | Status: %s",
                type, count, status);
        info("DATA", logMessage);
    }

    // Log de salvamento de dados
    public void dataSave(String type, int count, boolean success) {
        String status = success ? "SUCCESS" : "FAILED";
        String logMessage = String.format("[DATA_SAVE] Type: %s | Count: %d | Status: %s",
                type, count, status);
        info("DATA", logMessage);
    }

    // Log de erro com exceção
    public void exception(String category, String message, Exception e) {
        String logMessage = "[EXCEPTION] [" + category + "] " + message + " | Error: " + e.getMessage();
        plugin.getLogger().severe(logMessage);
        writeToFile(logMessage);
        writeToFile("Stack trace: " + e.toString());
    }

    // Escrever no arquivo
    private void writeToFile(String message) {
        try {
            FileWriter fw = new FileWriter(logFile, true);
            PrintWriter pw = new PrintWriter(fw);
            pw.println("[" + dateFormat.format(new Date()) + "] " + message);
            pw.close();
        } catch (IOException e) {
            plugin.getLogger().severe("Erro ao escrever no arquivo de log!");
        }
    }

    // Criar separador no log
    public void separator() {
        writeToFile("==================================================");
    }

    // Log de inicialização
    public void startup(String message) {
        separator();
        info("STARTUP", message);
        separator();
    }

    // Log de desligamento
    public void shutdown(String message) {
        separator();
        info("SHUTDOWN", message);
        separator();
    }
}
