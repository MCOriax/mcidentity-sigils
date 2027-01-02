package io.github.mcoriax.mcidentitysigils.bukkit.bridge.mcagents;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import io.github.mcoriax.mcidentitysigils.tools.SigilToolPort;
import org.bukkit.Server;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/** Answers the AI tools from the running server. */
public final class BukkitSigilToolPort implements SigilToolPort {

    private final Server server;
    private final MCIdentitySigilsProvider provider;

    private final Consumer<UUID> refresh;

    public BukkitSigilToolPort(Server server, MCIdentitySigilsProvider provider, Consumer<UUID> refresh) {
        this.server = server;
        this.provider = provider;
        this.refresh = refresh;
    }

    @Override
    public boolean mayWear(UUID playerUuid, String code) {
        Player player = server.getPlayer(playerUuid);
        return player != null && Permissions.mayWear(player, Sigil.normalize(code));
    }

    @Override
    public Optional<UUID> findOnline(String nameOrUuid) {
        Player player = server.getPlayerExact(nameOrUuid);
        if (player == null) {
            try {
                player = server.getPlayer(UUID.fromString(nameOrUuid));
            } catch (IllegalArgumentException e) {
                return Optional.empty();
            }
        }
        return Optional.ofNullable(player).map(Player::getUniqueId);
    }

    @Override
    public CompletableFuture<String> wear(UUID playerUuid, String code) {
        Sigil sigil = code == null ? null : provider.getSigil(code).orElse(null);
        if (code != null && sigil == null) {
            return CompletableFuture.completedFuture("Error: there is no sigil " + code + ".");
        }
        CompletableFuture<Void> change = sigil == null ? provider.clearActiveSigil(playerUuid)
            : provider.setActiveSigil(playerUuid, sigil.code());
        return change.thenApply(done -> {
            refresh.accept(playerUuid);
            return sigil == null ? "The sigil is taken off." : "Now wearing " + sigil.displayName() + ".";
        });
    }

    @Override
    public boolean isOnlinePlayer(UUID playerUuid) {
        return server.getPlayer(playerUuid) != null;
    }

    @Override
    public Collection<Sigil> sigils() {
        return provider.getSigils();
    }

    @Override
    public Optional<String> activeSigil(UUID playerUuid) {
        return provider.getActiveSigil(playerUuid);
    }
}
