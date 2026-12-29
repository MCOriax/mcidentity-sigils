package io.github.mcoriax.mcidentitysigils.common;

import io.github.mcengine.mclibs.api.agent.AgentAccess;
import io.github.mcengine.mclibs.api.agent.AgentsSettings;
import io.github.mcengine.mclibs.api.agent.Modality;
import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The whole API of MCIdentitySigils. Take it from Bukkit's services manager.
 * Every function may be called on any thread and none blocks.
 */
public class MCIdentitySigilsProvider {

    private final SigilRegistry registry = new SigilRegistry();
    private final IMCIdentitySigilsDB database;
    private final WornSigils worn;
    private final AgentAccess agents;

    /**
     * @param database The storage.
     * @param agents   The {@code agents} block of the settings.
     */
    public MCIdentitySigilsProvider(IMCIdentitySigilsDB database, AgentAccess agents) {
        this.database = Objects.requireNonNull(database, "database");
        this.agents = Objects.requireNonNull(agents, "agents");
        this.worn = new WornSigils(database);
    }

    /**
     * Adds a sigil players can wear.
     *
     * @param sigil The sigil.
     * @return False when a sigil with this code exists; that one is kept.
     */
    public boolean registerSigil(Sigil sigil) {
        return registry.register(sigil);
    }

    /** @return Every registered sigil, ordered by code. */
    public Collection<Sigil> getSigils() {
        return registry.all();
    }

    /**
     * @param code The code, in any letter case.
     * @return The registered sigil, or empty.
     */
    public Optional<Sigil> getSigil(String code) {
        return registry.get(code);
    }

    /**
     * @param playerUuid The player's UUID.
     * @return The code an online player wears, from RAM; empty when none or not loaded.
     */
    public Optional<String> getActiveSigil(UUID playerUuid) {
        return worn.worn(playerUuid);
    }

    /**
     * @param playerUuid The player's UUID, online or not.
     * @return The code the player wears, from storage.
     */
    public CompletableFuture<Optional<String>> loadActiveSigil(UUID playerUuid) {
        return database.getEquippedSigil(playerUuid);
    }

    /**
     * Makes a player wear a sigil. No permission is checked, and the code need not be registered.
     *
     * @param playerUuid The player's UUID.
     * @param code       The sigil code.
     * @return Completes when it is stored.
     */
    public CompletableFuture<Void> setActiveSigil(UUID playerUuid, String code) {
        return worn.set(playerUuid, Objects.requireNonNull(code, "code"));
    }

    /**
     * Takes off the sigil of a player.
     *
     * @param playerUuid The player's UUID.
     * @return Completes when it is stored.
     */
    public CompletableFuture<Void> clearActiveSigil(UUID playerUuid) {
        return worn.set(playerUuid, null);
    }

    /**
     * Reads a joining player into RAM. MCIdentitySigils calls it.
     *
     * @param playerUuid The player's UUID.
     * @return Completes when it is loaded.
     */
    public CompletableFuture<Void> loadSession(UUID playerUuid) {
        return worn.load(playerUuid);
    }

    /**
     * Drops a leaving player from RAM. MCIdentitySigils calls it.
     *
     * @param playerUuid The player's UUID.
     */
    public void removeSession(UUID playerUuid) {
        worn.forget(playerUuid);
    }

    /** @return The {@code agents} block of the settings. */
    public AgentsSettings getAgentsSettings() {
        return agents.settings();
    }

    /** @return The text model the agent work runs on. */
    public String getAgentsModel() {
        return agents.model(Modality.TEXT);
    }

    /** @return The API key of the agent work. Never log it. */
    public String getAgentsToken() {
        return agents.token();
    }
}
