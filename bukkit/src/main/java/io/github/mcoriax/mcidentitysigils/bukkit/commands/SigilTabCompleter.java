package io.github.mcoriax.mcidentitysigils.bukkit.commands;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

/** Suggests only what the sender may use. */
public final class SigilTabCompleter implements TabCompleter {

    private static final Map<String, String> SUBCOMMANDS = Map.of("list", Permissions.LIST,
        "check", Permissions.CHECK, "wear", Permissions.WEAR, "unwear", Permissions.UNWEAR);

    private final MCIdentitySigilsProvider provider;

    public SigilTabCompleter(MCIdentitySigilsProvider provider) {
        this.provider = provider;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return matching(SUBCOMMANDS.keySet().stream()
                .filter(name -> sender.hasPermission(SUBCOMMANDS.get(name))).sorted(), args[0]);
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("wear") && sender.hasPermission(Permissions.WEAR)) {
            return matching(provider.getSigils().stream().map(Sigil::code)
                .filter(code -> Permissions.mayWear(sender, code)), args[1]);
        }
        // Null makes the server complete player names.
        if (args.length == 2 && args[0].equalsIgnoreCase("check") && sender.hasPermission(Permissions.CHECK_OTHERS)
                || args.length == 2 && args[0].equalsIgnoreCase("unwear") && sender.hasPermission(Permissions.UNWEAR_OTHERS)
                || args.length == 3 && args[0].equalsIgnoreCase("wear") && sender.hasPermission(Permissions.WEAR_OTHERS)) {
            return null;
        }
        return List.of();
    }

    private static List<String> matching(Stream<String> candidates, String typed) {
        String prefix = typed.toLowerCase(Locale.ROOT);
        return candidates.filter(candidate -> candidate.startsWith(prefix)).toList();
    }
}
