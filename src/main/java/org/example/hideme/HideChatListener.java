package org.example.hideme;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class HideChatListener implements Listener {

    private final HideMe plugin;

    public HideChatListener(HideMe plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {

        Player player = event.getPlayer();

        if (!plugin.getConfig().getBoolean(
                "hide." + player.getUniqueId()
        )) {
            return;
        }

        String message = event.getMessage();

        // Запрещаем оригинальное сообщение
        event.setCancelled(true);

        // Отправляем вместо него через консоль
        Bukkit.getScheduler().runTask(plugin, () ->
                Bukkit.dispatchCommand(
                        Bukkit.getConsoleSender(),
                        "say " + message
                )
        );
    }
}