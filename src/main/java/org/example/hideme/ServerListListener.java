package org.example.hideme;

import com.destroystokyo.paper.event.server.PaperServerListPingEvent;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.UUID;
import java.util.Iterator;

public class ServerListListener implements Listener {

    private final HideMe plugin;

    public ServerListListener(HideMe plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onServerListPing(PaperServerListPingEvent event) {
        int hiddenCount = 0;

        ConfigurationSection section = plugin.getConfig().getConfigurationSection("hide");
        if (section != null) {
            for (String uuidString : section.getKeys(false)) {
                UUID hideuuid = UUID.fromString(uuidString);
                for (Player player : Bukkit.getOnlinePlayers()) {
                    UUID uuid = player.getUniqueId();
                    if (uuid.equals(hideuuid)) {
                        hiddenCount += 1;
                        continue;
                    }
                }
            }
        }

        event.setNumPlayers(event.getNumPlayers() - hiddenCount);

        Iterator<PaperServerListPingEvent.ListedPlayerInfo> iterator =
                event.getListedPlayers().iterator();
        while (iterator.hasNext()) {

            PaperServerListPingEvent.ListedPlayerInfo players = iterator.next();

            UUID uuid = players.id();

            if (plugin.getConfig().getBoolean("hide." + uuid)) {
                iterator.remove();
            }
        }


    }
}