package io.github.mcoriax.mcidentitysigils.bukkit.listeners;

import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Loads the worn sigil on join and drops it on quit. */
public final class SigilSessionListener implements Listener {

    private final MCIdentitySigilsProvider provider;
    private final Consumer<UUID> refresh;
    private final Logger logger;

    public SigilSessionListener(MCIdentitySigilsProvider provider, Consumer<UUID> refresh, Logger logger) {
        this.provider = provider;
        this.refresh = refresh;
        this.logger = logger;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        load(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        provider.removeSession(event.getPlayer().getUniqueId());
    }

    public void load(UUID playerUuid) {
        provider.loadSession(playerUuid).thenRun(() -> refresh.accept(playerUuid)).exceptionally(error -> {
            logger.log(Level.WARNING, "Could not load the sigil of " + playerUuid, error);
            return null;
        });
    }
}
