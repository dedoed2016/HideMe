package org.example.hideme;

import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.UUID;

public class JoinListener implements Listener {
    private final HideMe plugin;
    public JoinListener(HideMe plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(org.bukkit.event.player.PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (player != null) {
            ConfigurationSection section = plugin.getConfig().getConfigurationSection("hide");
            if (section != null) {
                for (String uuidString : section.getKeys(false)) {
                    UUID uuid = UUID.fromString(uuidString);
                    Player hidePlayer = Bukkit.getPlayer(uuid);
                    if (hidePlayer == null) {
                        continue;
                    }
                    if (player.equals(hidePlayer)) {
                        if (!player.hasMetadata("vanished")){
                            player.setMetadata(
                                    "vanished",
                                    new FixedMetadataValue(plugin, true)
                            );
                        }
                        for (Player viewer : Bukkit.getOnlinePlayers()) {
                            if (viewer.equals(hidePlayer)) {
                                continue;
                            }
                            viewer.hidePlayer(plugin, hidePlayer);
                        }
                        continue;
                    }
                    player.hidePlayer(plugin, hidePlayer);
                }
            }
        }
        else {
            Bukkit.getLogger().severe("Критическая ошибка, player вернул null.");
        }
    }
}