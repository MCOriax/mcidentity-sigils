package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** What the AI tools read from the server. */
public interface SigilToolPort {

    boolean isOnlinePlayer(UUID playerUuid);

    Collection<Sigil> sigils();

    Optional<String> activeSigil(UUID playerUuid);

    /** Whether an online player may choose the sigil. */
    boolean mayWear(UUID playerUuid, String code);

    /** The online player with this exact name or UUID. */
    Optional<UUID> findOnline(String nameOrUuid);

    /** Makes a player wear a sigil, or none when the code is null; answers with a sentence. */
    CompletableFuture<String> wear(UUID playerUuid, String code);
}
