package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

/** What the AI tools read from the server. */
public interface SigilToolPort {

    boolean isOnlinePlayer(UUID playerUuid);

    Collection<Sigil> sigils();

    Optional<String> activeSigil(UUID playerUuid);
}
