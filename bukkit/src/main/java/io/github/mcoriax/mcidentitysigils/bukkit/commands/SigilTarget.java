package io.github.mcoriax.mcidentitysigils.bukkit.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static io.github.mcoriax.mcidentitysigils.bukkit.util.Chat.CHAT;

/** Whom a command is about: the sender, or a named online player for a sender with the {@code .others} node. */
final class SigilTarget {

    private SigilTarget() {
    }

    /** Null when there is nobody, and then the sender was told why. */
    static Player of(CommandSender sender, String playerName, String othersNode) {
        if (playerName == null) {
            if (sender instanceof Player player) {
                return player;
            }
            CHAT.error(sender, "Only a player wears a sigil. Name a player.");
            return null;
        }
        if (!sender.hasPermission(othersNode)) {
            CHAT.error(sender, "You do not have permission to do that.");
            return null;
        }
        Player target = sender.getServer().getPlayerExact(playerName);
        if (target == null) {
            CHAT.error(sender, "That player is not online.");
        }
        return target;
    }
}
