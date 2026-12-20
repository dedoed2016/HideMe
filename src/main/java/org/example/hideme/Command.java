package org.example.hideme;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.UUID;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;


public class Command implements CommandExecutor {

    private final HideMe plugin;

    public Command(HideMe plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            org.bukkit.command.Command command,
            String label,
            String[] args
    ) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Эту команду может использовать только игрок.");
            return true;
        }

        Player player = (Player) sender;
        String name = player.getName();
        UUID uuid = player.getUniqueId();

        if (!player.isOp()) {
            player.sendMessage(
                    ChatColor.RED + "У вас нет прав на эту команду."
            );
            return true;
        }




            Player hiddenPlayer = player;
            //  если не 0
            if (plugin.getConfig().getString("hide." + uuid) != null) {
                plugin.getConfig().set("hide." + uuid, null);
                for (Player viewer : Bukkit.getOnlinePlayers()) {
                    if (viewer.equals(hiddenPlayer)) {
                        continue;
                    }
                    viewer.showPlayer(plugin, hiddenPlayer);
                }
                player.removeMetadata("vanished", plugin);
                player.sendMessage("hide выключен!");
                for (Player viewer : Bukkit.getOnlinePlayers()) {
                    viewer.sendMessage(Component.text(name + " присоединился к игре")
                            .color(NamedTextColor.YELLOW));
                }

            } else { //  если 0
                plugin.getConfig().set("hide." + uuid, true);
                plugin.saveConfig();
                    for (Player viewer : Bukkit.getOnlinePlayers()) {
                        if (viewer.equals(hiddenPlayer)) {
                            continue;
                        }
                        viewer.hidePlayer(plugin, hiddenPlayer);
                    }
                player.sendMessage("hide включён!");

                for (Player viewer : Bukkit.getOnlinePlayers()) {
                    viewer.sendMessage(Component.text(name + " покинул игру")
                            .color(NamedTextColor.YELLOW));
                    }
                player.setMetadata(
                        "vanished",
                        new FixedMetadataValue(plugin, true)
                );
                }








        return true;
    }
}