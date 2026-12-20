package org.example.hideme;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class HideMe extends JavaPlugin {

    private final Set<UUID> hiddenPlayers = new HashSet<>();

    @Override
    public void onEnable() {
        getLogger().info("HideMe загружен");

        Bukkit.getPluginManager().registerEvents(
                new JoinListener(this),
                this
        );

        Bukkit.getPluginManager().registerEvents(
                new HideMessageListener(this),
                this
        );

        Bukkit.getPluginManager().registerEvents(
                new HideChatListener(this),
                this
        );

        Bukkit.getPluginManager().registerEvents(
                new HideCommandListener(this),
                this
        );

        Bukkit.getPluginManager().registerEvents(
                new ServerListListener(this),
                this
        );


        getCommand("hide").setExecutor(
                new Command(this)
        );

    }
}