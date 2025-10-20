package com.exemplo.plugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class ExampleCommand implements CommandExecutor {

    private final JavaPlugin plugin;

    public ExampleCommand(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("example")) {
            sender.sendMessage("This is an example command!");
            return true;
        }
        return false;
    }
}