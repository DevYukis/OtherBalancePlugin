package com.exemplo.plugin;

import com.exemplo.plugin.commands.*;
import com.exemplo.plugin.currency.CurrencyManager;
import com.exemplo.plugin.utils.Logger;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    
    private CurrencyManager currencyManager;
    private Logger customLogger;

    @Override
    public void onEnable() {
        // Inicializar logger customizado
        customLogger = new Logger(this);
        
        // Banner de inicialização estilizado
        printStartupBanner();
        
        customLogger.startup("Iniciando OtherBalances v1.0.0...");
        
        // Salvar configuração padrão se não existir
        saveDefaultConfig();
        customLogger.info("CONFIG", "Arquivo de configuração carregado");
        
        // Inicializar gerenciador de moedas
        currencyManager = new CurrencyManager(this);
        customLogger.info("CURRENCY", "Gerenciador de moedas inicializado");
        
        // Registrar comandos
        registerCommands();
        
        // Iniciar salvamento automático
        startAutoSave();
        
        customLogger.startup("OtherBalances v1.0.0 ativado com sucesso!");
        customLogger.info("STATS", "Moedas carregadas: " + currencyManager.getAllCurrencies().size());
        
        // Mensagem final
        printSuccessBanner();
    }
    
    private void printStartupBanner() {
        getLogger().info("========================================================");
        getLogger().info("");
        getLogger().info("   ▒█████  ▄▄▄█████▓ ██░ ██ ▓█████  ██▀███  ");
        getLogger().info("  ▒██▒  ██▒▓  ██▒ ▓▒▓██░ ██▒▓█   ▀ ▓██ ▒ ██▒");
        getLogger().info("  ▒██░  ██▒▒ ▓██░ ▒░▒██▀▀██░▒███   ▓██ ░▄█ ▒");
        getLogger().info("  ▒██   ██░░ ▓██▓ ░ ░▓█ ░██ ▒▓█  ▄ ▒██▀▀█▄  ");
        getLogger().info("  ░ ████▓▒░  ▒██▒ ░ ░▓█▒░██▓░▒████▒░██▓ ▒██▒");
        getLogger().info("  ░ ▒░▒░▒░   ▒ ░░    ▒ ░░▒░▒░░ ▒░ ░░ ▒▓ ░▒▓░");
        getLogger().info("    ░ ▒ ▒░     ░     ▒ ░▒░ ░ ░ ░  ░  ░▒ ░ ▒░");
        getLogger().info("  ░ ░ ░ ▒    ░       ░  ░░ ░   ░     ░░   ░ ");
        getLogger().info("      ░ ░            ░  ░  ░   ░  ░   ░     ");
        getLogger().info("");
        getLogger().info("  ██▄   ██▓ █    ██  ██ ▄█▀ ██▓");
        getLogger().info("  ▒██  ██▒▒██  ██▒ ██▄█▒ ▓██▒");
        getLogger().info("   ▒██ ██░ ▒██ ██░▓███▄░ ▒██▒");
        getLogger().info("   ░ ▐██▓░ ░ ▐██▓░▓██ █▄ ░██░");
        getLogger().info("   ░ ██▒▓░ ░ ██▒▓░▒██▒ █▄░██░");
        getLogger().info("    ██▒▒▒   ██▒▒▒ ▒ ▒▒ ▓▒░▓  ");
        getLogger().info("  ▓██ ░▒░ ▓██ ░▒░ ░ ░▒ ▒░ ▒ ░");
        getLogger().info("  ▒ ▒ ░░  ▒ ▒ ░░  ░ ░░ ░  ▒ ░");
        getLogger().info("  ░ ░     ░ ░     ░  ░    ░  ");
        getLogger().info("  ░ ░     ░ ░            ░  ");
        getLogger().info("");
        getLogger().info("  ┌─────────────────────────────────────────────────┐");
        getLogger().info("  │   OTHERBALANCES - Sistema Multi-Moedas v1.0.0   │");
        getLogger().info("  │              Desenvolvido por DevYuki            │");
        getLogger().info("  └─────────────────────────────────────────────────┘");
        getLogger().info("");
        getLogger().info("========================================================");
    }
    
    private void printSuccessBanner() {
        getLogger().info("");
        getLogger().info("╔════════════════════════════════════════════════════╗");
        getLogger().info("║                                                    ║");
        getLogger().info("║        ✓ OTHERBALANCES ATIVADO COM SUCESSO!       ║");
        getLogger().info("║                                                    ║");
        getLogger().info("║  ➤ Versão: 1.0.0                                   ║");
        getLogger().info("║  ➤ Autor: DevYuki                                  ║");
        getLogger().info("║  ➤ Moedas Carregadas: " + String.format("%-28s", currencyManager.getAllCurrencies().size()) + "║");
        getLogger().info("║  ➤ Sistema de Logs: ATIVO                          ║");
        getLogger().info("║  ➤ Auto-Save: ATIVO (5 min)                        ║");
        getLogger().info("║                                                    ║");
        getLogger().info("║  📖 Use /othercoins para ver todos os comandos    ║");
        getLogger().info("║                                                    ║");
        getLogger().info("╚════════════════════════════════════════════════════╝");
        getLogger().info("");
    }

    @Override
    public void onDisable() {
        customLogger.shutdown("Desligando OtherBalances v1.0.0...");
        
        // Salvar todos os dados antes de desligar
        if (currencyManager != null) {
            customLogger.info("DATA", "Salvando dados antes do desligamento...");
            currencyManager.saveAll();
            customLogger.info("DATA", "Dados salvos com sucesso");
        }
        
        customLogger.shutdown("OtherBalances v1.0.0 desativado com sucesso!");
        
        // Banner de desligamento
        printShutdownBanner();
    }
    
    private void printShutdownBanner() {
        getLogger().info("");
        getLogger().info("╔════════════════════════════════════════════════════╗");
        getLogger().info("║                                                    ║");
        getLogger().info("║        ✓ OTHERBALANCES DESATIVADO COM SUCESSO     ║");
        getLogger().info("║                                                    ║");
        getLogger().info("║  ➤ Dados salvos: SIM                               ║");
        getLogger().info("║  ➤ Logs gerados: SIM                               ║");
        getLogger().info("║  ➤ Status: Desligamento limpo                      ║");
        getLogger().info("║                                                    ║");
        getLogger().info("║        Obrigado por usar OtherBalances!           ║");
        getLogger().info("║              Desenvolvido por DevYuki              ║");
        getLogger().info("║                                                    ║");
        getLogger().info("╚════════════════════════════════════════════════════╝");
        getLogger().info("");
    }
    
    private void registerCommands() {
        customLogger.info("COMMANDS", "Registrando comandos...");
        
        // Comandos com prefixo "ot"
        getCommand("otbal").setExecutor(new CurrencyCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /otbal");
        
        getCommand("otpay").setExecutor(new PayCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /otpay");
        
        getCommand("otadd").setExecutor(new AdminCurrencyCommand(this, "add"));
        customLogger.debug("COMMANDS", "Registrado: /otadd");
        
        getCommand("otremove").setExecutor(new AdminCurrencyCommand(this, "remove"));
        customLogger.debug("COMMANDS", "Registrado: /otremove");
        
        getCommand("otset").setExecutor(new AdminCurrencyCommand(this, "set"));
        customLogger.debug("COMMANDS", "Registrado: /otset");
        
        // Comando principal com help elaborado
        getCommand("othercoins").setExecutor(new OtherCoinsCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /othercoins (com aliases)");
        
        // Novos comandos
        getCommand("otcurrency").setExecutor(new CurrencyEditorCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /otcurrency (editor de moedas)");
        
        getCommand("ottop").setExecutor(new TopCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /ottop (ranking)");
        
        getCommand("otgive").setExecutor(new GiveAllCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /otgive (distribuição em massa)");
        
        getCommand("otdebug").setExecutor(new DebugCommand(this));
        customLogger.debug("COMMANDS", "Registrado: /otdebug (informações de debug)");
        
        customLogger.info("COMMANDS", "Todos os comandos registrados com sucesso!");
        getLogger().info("Comandos: /otbal, /otpay, /otadd, /otremove, /otset, /othercoins, /otcurrency, /ottop, /otgive, /otdebug");
    }
    
    private void startAutoSave() {
        int saveInterval = getConfig().getInt("settings.save-interval", 300);
        
        // Converter segundos para ticks (20 ticks = 1 segundo)
        long ticks = saveInterval * 20L;
        
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, new Runnable() {
            public void run() {
                customLogger.info("AUTO_SAVE", "Executando salvamento automático...");
                currencyManager.saveAll();
                customLogger.info("AUTO_SAVE", "Salvamento automático concluído");
            }
        }, ticks, ticks);
        
        customLogger.info("AUTO_SAVE", "Salvamento automático configurado: " + saveInterval + " segundos (" + (saveInterval / 60) + " minutos)");
        getLogger().info("Salvamento automático: a cada " + saveInterval + "s");
    }
    
    public CurrencyManager getCurrencyManager() {
        return currencyManager;
    }
    
    public Logger getCustomLogger() {
        return customLogger;
    }
}