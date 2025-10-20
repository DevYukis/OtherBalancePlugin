package com.exemplo.plugin.commands;

import com.exemplo.plugin.Main;
import com.exemplo.plugin.currency.Currency;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

public class OtherCoinsCommand implements CommandExecutor {
    private Main plugin;

    public OtherCoinsCommand(Main plugin) {
        this.plugin = plugin;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        plugin.getCustomLogger().command(
            sender instanceof Player ? ((Player)sender).getName() : "CONSOLE",
            "othercoins",
            args
        );

        // Sem argumentos ou com "help" - mostrar ajuda
        if (args.length == 0 || (args.length == 1 && args[0].equalsIgnoreCase("help"))) {
            if (sender.hasPermission("otherbalances.admin")) {
                showAdminHelp(sender);
            } else {
                showPlayerHelp(sender);
            }
            return true;
        }

        String subCommand = args[0].toLowerCase();

        // Comando de informações
        if (subCommand.equals("info")) {
            showInfo(sender);
            return true;
        }

        // Comandos de admin
        if (!sender.hasPermission("otherbalances.admin")) {
            sender.sendMessage(c("&8[&6OtherCoins&8] &cVocê não tem permissão para isso!"));
            plugin.getCustomLogger().validation("PERMISSION", false, sender.getName() + " tentou usar: " + subCommand);
            return true;
        }

        // Reload
        if (subCommand.equals("reload")) {
            reloadPlugin(sender);
            return true;
        }

        // Save
        if (subCommand.equals("save")) {
            saveData(sender);
            return true;
        }

        // Debug
        if (subCommand.equals("debug")) {
            toggleDebug(sender);
            return true;
        }

        // Comando desconhecido
        sender.sendMessage(c("&8[&6OtherCoins&8] &cComando desconhecido! Use &e/othercoins help"));
        return true;
    }

    private void showPlayerHelp(CommandSender sender) {
        sender.sendMessage("");
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(c("         &6&l⛃ OTHERCOINS &8- &fSistema de Moedas &6&l⛃"));
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
        sender.sendMessage(c("  &e&l► &6Comandos de Saldo:"));
        sender.sendMessage(c("    &e/otbal list &8- &7Lista todas as moedas disponíveis"));
        sender.sendMessage(c("    &e/otbal <moeda> &8- &7Verifica seu saldo"));
        sender.sendMessage(c("    &e/otbal <moeda> <player> &8- &7Ver saldo de outro jogador"));
        sender.sendMessage("");
        sender.sendMessage(c("  &e&l► &6Comandos de Transferência:"));
        sender.sendMessage(c("    &e/otpay <moeda> <player> <quantia> &8- &7Transferir moeda"));
        sender.sendMessage(c("    &7Exemplo: &f/otpay coins Steve 100"));
        sender.sendMessage("");
        sender.sendMessage(c("  &e&l► &6Informações:"));
        sender.sendMessage(c("    &e/othercoins info &8- &7Informações do plugin"));
        sender.sendMessage("");
        sender.sendMessage(c("  &8&o» Aliases: /ot, /otc, /ocoins"));
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
    }

    private void showAdminHelp(CommandSender sender) {
        sender.sendMessage("");
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(c("       &6&l⚡ OTHERCOINS ADMIN &8- &fMenu Completo &6&l⚡"));
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
        sender.sendMessage(c("  &a&l♦ &2COMANDOS DE JOGADOR:"));
        sender.sendMessage("");
        sender.sendMessage(c("    &e/otbal list"));
        sender.sendMessage(c("      &8↳ &7Lista todas as moedas disponíveis"));
        sender.sendMessage("");
        sender.sendMessage(c("    &e/otbal <moeda> [player]"));
        sender.sendMessage(c("      &8↳ &7Ver saldo de uma moeda"));
        sender.sendMessage(c("      &8↳ &fExemplo: &7/otbal coins Steve"));
        sender.sendMessage("");
        sender.sendMessage(c("    &e/otpay <moeda> <player> <quantia>"));
        sender.sendMessage(c("      &8↳ &7Transferir moeda para outro jogador"));
        sender.sendMessage(c("      &8↳ &fExemplo: &7/otpay cash Alex 50"));
        sender.sendMessage("");
        sender.sendMessage(c("  &c&l♦ &4COMANDOS DE ADMINISTRAÇÃO:"));
        sender.sendMessage("");
        sender.sendMessage(c("    &c/otadd <moeda> <player> <quantia>"));
        sender.sendMessage(c("      &8↳ &7Adiciona moeda para um jogador"));
        sender.sendMessage(c("      &8↳ &fExemplo: &7/otadd coins Steve 1000"));
        sender.sendMessage("");
        sender.sendMessage(c("    &c/otremove <moeda> <player> <quantia>"));
        sender.sendMessage(c("      &8↳ &7Remove moeda de um jogador"));
        sender.sendMessage(c("      &8↳ &fExemplo: &7/otremove cash Steve 50"));
        sender.sendMessage("");
        sender.sendMessage(c("    &c/otset <moeda> <player> <quantia>"));
        sender.sendMessage(c("      &8↳ &7Define o saldo de um jogador"));
        sender.sendMessage(c("      &8↳ &fExemplo: &7/otset coins Steve 5000"));
        sender.sendMessage("");
        sender.sendMessage(c("  &d&l♦ &5COMANDOS DE GERENCIAMENTO:"));
        sender.sendMessage("");
        sender.sendMessage(c("    &d/othercoins reload"));
        sender.sendMessage(c("      &8↳ &7Recarrega as configurações do plugin"));
        sender.sendMessage("");
        sender.sendMessage(c("    &d/othercoins save"));
        sender.sendMessage(c("      &8↳ &7Salva todos os dados manualmente"));
        sender.sendMessage("");
        sender.sendMessage(c("    &d/othercoins debug"));
        sender.sendMessage(c("      &8↳ &7Ativa/desativa modo debug"));
        sender.sendMessage("");
        sender.sendMessage(c("    &d/othercoins info"));
        sender.sendMessage(c("      &8↳ &7Mostra informações do plugin"));
        sender.sendMessage("");
        sender.sendMessage(c("  &8&o» Aliases: /ot, /otc, /ocoins, /otherbalances"));
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
    }

    private void showInfo(CommandSender sender) {
        int currencyCount = plugin.getCurrencyManager().getAllCurrencies().size();
        int activeCurrencies = 0;
        
        for (Currency currency : plugin.getCurrencyManager().getAllCurrencies().values()) {
            if (currency.isEnabled()) {
                activeCurrencies++;
            }
        }

        sender.sendMessage("");
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage(c("    &6&l⛃ &6OTHERCOINS &8- &fInformações &6&l⛃"));
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
        sender.sendMessage(c("  &e► &fVersão: &a1.0.0"));
        sender.sendMessage(c("  &e► &fAutor: &aSeu Nome"));
        sender.sendMessage(c("  &e► &fMinecraft: &a1.7.10"));
        sender.sendMessage("");
        sender.sendMessage(c("  &6&lEstatísticas:"));
        sender.sendMessage(c("    &e● &fMoedas Configuradas: &a" + currencyCount));
        sender.sendMessage(c("    &e● &fMoedas Ativas: &a" + activeCurrencies));
        sender.sendMessage(c("    &e● &fModo Debug: " + (plugin.getCustomLogger().isDebugMode() ? "&aAtivado" : "&cDesativado")));
        sender.sendMessage("");
        
        if (sender.hasPermission("otherbalances.admin")) {
            sender.sendMessage(c("  &6&lMoedas Carregadas:"));
            for (Map.Entry<String, Currency> entry : plugin.getCurrencyManager().getAllCurrencies().entrySet()) {
                Currency currency = entry.getValue();
                String status = currency.isEnabled() ? "&a✔" : "&c✘";
                sender.sendMessage(c("    " + status + " &f" + currency.getDisplayName() + 
                                   " &7(" + currency.getId() + ") " + currency.getSymbol()));
            }
            sender.sendMessage("");
        }
        
        sender.sendMessage(c("&8&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"));
        sender.sendMessage("");
    }

    private void reloadPlugin(CommandSender sender) {
        sender.sendMessage(c("&8[&6OtherCoins&8] &eRecarregando configurações..."));
        plugin.getCustomLogger().info("CONFIG", "Reload iniciado por: " + sender.getName());
        
        try {
            plugin.reloadConfig();
            plugin.getCurrencyManager().loadCurrencies();
            plugin.getCurrencyManager().loadAll();
            
            sender.sendMessage(c("&8[&6OtherCoins&8] &a✔ Configurações recarregadas com sucesso!"));
            plugin.getCustomLogger().info("CONFIG", "Reload concluído com sucesso");
        } catch (Exception e) {
            sender.sendMessage(c("&8[&6OtherCoins&8] &c✘ Erro ao recarregar! Veja o console."));
            plugin.getCustomLogger().exception("CONFIG", "Erro durante reload", e);
        }
    }

    private void saveData(CommandSender sender) {
        sender.sendMessage(c("&8[&6OtherCoins&8] &eSalvando dados..."));
        plugin.getCustomLogger().info("DATA", "Salvamento manual iniciado por: " + sender.getName());
        
        try {
            plugin.getCurrencyManager().saveAll();
            sender.sendMessage(c("&8[&6OtherCoins&8] &a✔ Dados salvos com sucesso!"));
            plugin.getCustomLogger().info("DATA", "Salvamento manual concluído");
        } catch (Exception e) {
            sender.sendMessage(c("&8[&6OtherCoins&8] &c✘ Erro ao salvar! Veja o console."));
            plugin.getCustomLogger().exception("DATA", "Erro durante salvamento manual", e);
        }
    }

    private void toggleDebug(CommandSender sender) {
        boolean newState = !plugin.getCustomLogger().isDebugMode();
        plugin.getCustomLogger().setDebugMode(newState);
        
        if (newState) {
            sender.sendMessage(c("&8[&6OtherCoins&8] &aModo debug &lATIVADO"));
            sender.sendMessage(c("&8[&6OtherCoins&8] &7Logs detalhados serão exibidos no console"));
        } else {
            sender.sendMessage(c("&8[&6OtherCoins&8] &cModo debug &lDESATIVADO"));
        }
    }

    private String c(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }
}
