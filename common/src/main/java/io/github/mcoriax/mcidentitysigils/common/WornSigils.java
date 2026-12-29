package io.github.mcoriax.mcidentitysigils.common;

import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

/** The worn sigil of each online player in RAM, written to storage first. */
final class WornSigils {

    private final IMCIdentitySigilsDB database;
    /** A loaded player is a key; the value is empty when nothing is worn. */
    private final Map<UUID, Optional<String>> online = new ConcurrentHashMap<>();

    WornSigils(IMCIdentitySigilsDB database) {
        this.database = database;
    }

    Optional<String> worn(UUID playerUuid) {
        return online.getOrDefault(playerUuid, Optional.empty());
    }

    CompletableFuture<Void> load(UUID playerUuid) {
        online.put(playerUuid, Optional.empty());
        return database.getEquippedSigil(playerUuid)
            .thenAccept(code -> online.computeIfPresent(playerUuid, (uuid, old) -> code));
    }

    void forget(UUID playerUuid) {
        online.remove(playerUuid);
    }

    CompletableFuture<Void> set(UUID playerUuid, String code) {
        String folded = code == null ? null : Sigil.normalize(code);
        return database.setEquippedSigil(playerUuid, folded)
            .thenRun(() -> online.computeIfPresent(playerUuid, (uuid, old) -> Optional.ofNullable(folded)));
    }
}
