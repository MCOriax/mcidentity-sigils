package io.github.mcoriax.mcidentitysigils.bukkit.bridge.mcagents;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import io.github.mcoriax.mcidentitysigils.tools.SigilToolPort;
import org.bukkit.Server;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/** Answers the AI tools from the running server. */
public final class BukkitSigilToolPort implements SigilToolPort {

    private final Server server;
    private final MCIdentitySigilsProvider provider;

    public BukkitSigilToolPort(Server server, MCIdentitySigilsProvider provider) {
        this.server = server;
        this.provider = provider;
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
