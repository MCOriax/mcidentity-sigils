package io.github.mcoriax.mcidentitysigils.bukkit.commands;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.stream.Collectors;

import static io.github.mcoriax.mcidentitysigils.bukkit.util.Chat.CHAT;

/** /sigil list and /sigil check. */
final class SigilReads {

    private final MCIdentitySigilsProvider provider;

    SigilReads(MCIdentitySigilsProvider provider) {
        this.provider = provider;
    }

    void list(CommandSender sender, String[] args) {
        String sigils = provider.getSigils().stream().map(sigil -> sigil.code() + " (" + sigil.displayName() + ")")
            .collect(Collectors.joining(", "));
        CHAT.info(sender, sigils.isEmpty() ? "No sigil is registered." : "Sigils: " + sigils);
    }

    void check(CommandSender sender, String[] args) {
        Player target = SigilTarget.of(sender, args.length > 1 ? args[1] : null, Permissions.CHECK_OTHERS);
        if (target == null) {
            return;
        }
        String worn = provider.getActiveSigil(target.getUniqueId())
            .map(code -> provider.getSigil(code).map(Sigil::displayName).orElse(code)).orElse("none");
        CHAT.info(sender, (target.equals(sender) ? "Your sigil: " : "Sigil of " + target.getName() + ": ") + worn);
    }
}
