package io.github.mcoriax.mcidentitysigils.api.db;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** The storage of the worn sigil of each player. A failed call fails its future. */
public interface IMCIdentitySigilsDB {

    /**
     * Creates the table when it is missing.
     *
     * @return Completes when the storage is ready.
     */
    CompletableFuture<Void> initializeSchema();

    /**
     * Reads the sigil a player wears.
     *
     * @param playerUuid The player's UUID.
     * @return The code, or empty when the player wears none.
     */
    CompletableFuture<Optional<String>> getEquippedSigil(UUID playerUuid);

    /**
     * Stores the sigil a player wears.
     *
     * @param playerUuid The player's UUID.
     * @param code       The code, or null to wear none.
     * @return Completes when it is stored.
     */
    CompletableFuture<Void> setEquippedSigil(UUID playerUuid, String code);

    /** Closes the storage. */
    void shutdown();
}
