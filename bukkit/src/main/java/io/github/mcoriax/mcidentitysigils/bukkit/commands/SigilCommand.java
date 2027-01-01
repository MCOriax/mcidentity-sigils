package io.github.mcoriax.mcidentitysigils.bukkit.commands;

import io.github.mcengine.mclibs.bukkit.scheduler.PlatformScheduler;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.logging.Logger;

import static io.github.mcoriax.mcidentitysigils.bukkit.util.Chat.CHAT;

/** Routes /sigil to its subcommand and shows the help. */
public final class SigilCommand implements CommandExecutor {

    private final List<SigilAction> actions;

    public SigilCommand(MCIdentitySigilsProvider provider, PlatformScheduler scheduler, Consumer<UUID> refresh,
                        Logger logger) {
        SigilReads reads = new SigilReads(provider);
        SigilWearing wearing = new SigilWearing(provider, scheduler, refresh, logger);
        actions = List.of(
            new SigilAction("list", Permissions.LIST, "/sigil list", "list the sigils", reads::list),
            new SigilAction("check", Permissions.CHECK, "/sigil check", "show your sigil", reads::check),
            new SigilAction("wear", Permissions.WEAR, "/sigil wear <code>", "wear a sigil", wearing::wear),
            new SigilAction("unwear", Permissions.UNWEAR, "/sigil unwear", "take off your sigil", wearing::unwear));
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String name = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
        for (SigilAction action : actions) {
            if (action.name().equals(name)) {
                if (sender.hasPermission(action.permission())) {
                    action.runner().run(sender, args);
                } else {
                    CHAT.error(sender, "You do not have permission to do that.");
                }
                return true;
            }
        }
        help(sender);
        return true;
    }

    private void help(CommandSender sender) {
        if (!sender.hasPermission(Permissions.HELP)) {
            CHAT.error(sender, "You do not have permission to do that.");
            return;
        }
        for (SigilAction action : actions) {
            line(sender, action.permission(), action.usage(), action.description());
        }
        line(sender, Permissions.VERSION, "/sigil version check", "check for a newer version");
    }

    private static void line(CommandSender sender, String node, String usage, String description) {
        if (sender.hasPermission(node)) {
            sender.sendMessage(ChatColor.GRAY + "  " + usage + ChatColor.DARK_GRAY + " - " + description);
        }
    }
}
