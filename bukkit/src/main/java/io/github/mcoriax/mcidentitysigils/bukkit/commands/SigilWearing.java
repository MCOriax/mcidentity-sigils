package io.github.mcoriax.mcidentitysigils.bukkit.commands;

import io.github.mcengine.mclibs.bukkit.scheduler.PlatformScheduler;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;

import static io.github.mcoriax.mcidentitysigils.bukkit.util.Chat.CHAT;

/** /sigil wear and /sigil unwear. */
final class SigilWearing {

    private final MCIdentitySigilsProvider provider;
    private final PlatformScheduler scheduler;
    private final Consumer<UUID> refresh;
    private final Logger logger;

    SigilWearing(MCIdentitySigilsProvider provider, PlatformScheduler scheduler, Consumer<UUID> refresh, Logger logger) {
        this.provider = provider;
        this.scheduler = scheduler;
        this.refresh = refresh;
        this.logger = logger;
    }

    void wear(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            CHAT.error(sender, "Only a player wears a sigil.");
            return;
        }
        if (args.length < 2) {
            CHAT.error(sender, "Usage: /sigil wear <code>");
            return;
        }
        Optional<Sigil> sigil = provider.getSigils().stream()
            .filter(known -> known.code().equalsIgnoreCase(args[1])).findFirst();
        if (sigil.isEmpty()) {
            CHAT.error(sender, "There is no sigil " + args[1] + ".");
            return;
        }
        if (!Permissions.mayWear(player, sigil.get().code())) {
            CHAT.error(sender, "You may not wear that sigil.");
            return;
        }
        finish(player, provider.setActiveSigil(player.getUniqueId(), sigil.get().code()),
            "You wear " + sigil.get().displayName() + ".");
    }

    void unwear(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            CHAT.error(sender, "Only a player wears a sigil.");
            return;
        }
        finish(player, provider.clearActiveSigil(player.getUniqueId()), "You wear no sigil.");
    }

    private void finish(Player player, CompletableFuture<Void> change, String done) {
        change.whenComplete((nothing, error) -> {
            if (error != null) {
                logger.log(Level.WARNING, "Could not save the sigil of " + player.getUniqueId(), error);
            } else {
                refresh.accept(player.getUniqueId());
            }
            scheduler.runForEntity(player, () -> {
                if (error == null) {
                    CHAT.info(player, done);
                } else {
                    CHAT.error(player, "Your sigil could not be saved.");
                }
            });
        });
    }
}
