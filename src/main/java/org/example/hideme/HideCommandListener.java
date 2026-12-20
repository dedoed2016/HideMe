package org.example.hideme;

import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.UUID;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public class HideCommandListener implements Listener {
    private final HideMe plugin;

    public HideCommandListener(HideMe plugin) {
        this.plugin = plugin;
    }

    private boolean isHiddenTarget(String targetName) {
        ConfigurationSection section =
                plugin.getConfig().getConfigurationSection("hide");

        if (section == null) {
            return false;
        }

        for (String uuidString : section.getKeys(false)) {

            UUID uuid = UUID.fromString(uuidString);
            Player hiddenPlayer = Bukkit.getPlayer(uuid);

            if (hiddenPlayer == null) {
                continue;
            }

            if (hiddenPlayer.getName().equalsIgnoreCase(targetName)
                    || hiddenPlayer.getName().toLowerCase().startsWith(targetName.toLowerCase())) {
                return true;
            }
        }

        return false;
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        String message = event.getMessage();
        String[] args = message.split(" ");
        if (args[0].equalsIgnoreCase("/tell")) {
            if (args.length < 2) {
                return;
            }
            String targetName = args[1];
            if (isHiddenTarget(targetName)) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(
                        ChatColor.RED + "Указанный игрок не найден на сервере."
                );
            }
        }
        if (args[0].equalsIgnoreCase("/w")) {
            if (args.length < 2) {
                return;
            }
            String targetName = args[1];
            if (isHiddenTarget(targetName)) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(
                        ChatColor.RED + "Указанный игрок не найден на сервере."
                );
            }
        }
        if (args[0].equalsIgnoreCase("/m")) {
            if (args.length < 2) {
                return;
            }
            String targetName = args[1];
            if (isHiddenTarget(targetName)) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(
                        ChatColor.RED + "Указанный игрок не найден на сервере."
                );
            }
        }
        if (args[0].equalsIgnoreCase("/msg")) {
            if (args.length < 2) {
                return;
            }
            String targetName = args[1];
            if (isHiddenTarget(targetName)) {
                event.setCancelled(true);
                event.getPlayer().sendMessage(
                        ChatColor.RED + "Указанный игрок не найден на сервере."
                );
            }
        }
    }
}