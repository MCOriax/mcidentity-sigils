package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcengine.mclibs.api.agent.AgentTool;
import io.github.mcengine.mclibs.api.agent.ToolCaller;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SigilChangeToolsTest {

    private static final UUID ALEX = new UUID(0, 1);
    private String worn = "none";

    private final SigilToolPort port = new SigilToolPort() {
        @Override
        public boolean isOnlinePlayer(UUID playerUuid) {
            return ALEX.equals(playerUuid);
        }

        @Override
        public Collection<Sigil> sigils() {
            return List.of();
        }

        @Override
        public Optional<String> activeSigil(UUID playerUuid) {
            return Optional.empty();
        }

        @Override
        public boolean mayWear(UUID playerUuid, String code) {
            return false;
        }

        @Override
        public Optional<UUID> findOnline(String nameOrUuid) {
            return "Alex".equals(nameOrUuid) ? Optional.of(ALEX) : Optional.empty();
        }

        @Override
        public CompletableFuture<String> wear(UUID playerUuid, String code) {
            worn = code;
            return CompletableFuture.completedFuture("done");
        }
    };

    @Test
    void theServerRewardsByNameAndAPlayerNeedsTheWearNode() {
        List<AgentTool> tools = SigilChangeTools.all(port);
        tools.get(0).execute(Map.of("code", "star"), ToolCaller.player(ALEX)).join();
        assertEquals("none", worn);
        AgentTool give = tools.get(2);
        assertTrue(give.needsConfirmation());
        assertTrue(give.getCategories().contains(AgentTool.REWARD_CATEGORY));
        assertEquals("done", give.execute(Map.of("player", "Alex", "code", "star"), ToolCaller.SERVER).join());
        assertEquals("star", worn);
        give.execute(Map.of("player", "Alex", "code", "clear"), ToolCaller.SERVER).join();
        assertEquals(null, worn);
    }
}
