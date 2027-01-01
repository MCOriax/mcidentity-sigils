package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcengine.mclibs.api.agent.AgentTool;
import io.github.mcengine.mclibs.api.agent.ToolCaller;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/** A read-only tool that only an online player may run. */
abstract class PlayerSigilTool implements AgentTool {

    final SigilToolPort port;

    PlayerSigilTool(SigilToolPort port) {
        this.port = Objects.requireNonNull(port, "port");
    }

    @Override
    public final String getPermission() {
        return "mcoriax.mcidentity.sigil.tool." + getName();
    }

    @Override
    public final String getParametersJsonSchema() {
        return "{\"type\":\"object\",\"properties\":{},\"additionalProperties\":false}";
    }

    @Override
    public final CompletableFuture<String> execute(Map<String, Object> arguments, ToolCaller caller) {
        Optional<UUID> player = caller.playerUuid();
        if (player.isEmpty() || !port.isOnlinePlayer(player.get())) {
            return CompletableFuture.completedFuture("Error: " + getName() + " is only available to an in-game player.");
        }
        return CompletableFuture.completedFuture(answer(player.get()));
    }

    abstract String answer(UUID playerUuid);
}
