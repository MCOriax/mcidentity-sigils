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
        if (args.length < 2) {
            CHAT.error(sender, "Usage: /sigil wear <code>");
            return;
        }
        Player player = SigilTarget.of(sender, args.length > 2 ? args[2] : null, Permissions.WEAR_OTHERS);
        if (player == null) {
            return;
        }
        Optional<Sigil> sigil = provider.getSigils().stream()
            .filter(known -> known.code().equalsIgnoreCase(args[1])).findFirst();
        if (sigil.isEmpty()) {
            CHAT.error(sender, "There is no sigil " + args[1] + ".");
            return;
        }
        // An operator may give a player a sigil the player could not choose.
        if (player.equals(sender) && !Permissions.mayWear(player, sigil.get().code())) {
            CHAT.error(sender, "You may not wear that sigil.");
            return;
        }
        finish(sender, player, provider.setActiveSigil(player.getUniqueId(), sigil.get().code()),
            (player.equals(sender) ? "You wear " : player.getName() + " wears ") + sigil.get().displayName() + ".");
    }

    void unwear(CommandSender sender, String[] args) {
        Player player = SigilTarget.of(sender, args.length > 1 ? args[1] : null, Permissions.UNWEAR_OTHERS);
        if (player == null) {
            return;
        }
        finish(sender, player, provider.clearActiveSigil(player.getUniqueId()),
            (player.equals(sender) ? "You wear" : player.getName() + " wears") + " no sigil.");
    }

    private void finish(CommandSender sender, Player player, CompletableFuture<Void> change, String done) {
        change.whenComplete((nothing, error) -> {
            if (error != null) {
                logger.log(Level.WARNING, "Could not save the sigil of " + player.getUniqueId(), error);
            } else {
                refresh.accept(player.getUniqueId());
            }
            Runnable answer = () -> {
                if (error == null) {
                    CHAT.info(sender, done);
                } else {
                    CHAT.error(sender, "The sigil could not be saved.");
                }
            };
            if (sender instanceof Player asker) {
                scheduler.runForEntity(asker, answer);
            } else {
                answer.run();
            }
        });
    }
}
