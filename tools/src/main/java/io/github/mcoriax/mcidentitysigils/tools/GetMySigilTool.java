package io.github.mcoriax.mcidentitysigils.tools;

import java.util.List;
import java.util.UUID;

/** Tells a player which sigil they wear. */
public final class GetMySigilTool extends PlayerSigilTool {

    public GetMySigilTool(SigilToolPort port) {
        super(port);
    }

    @Override
    public String getName() {
        return "get_my_sigil";
    }

    @Override
    public String getDescription() {
        return "Read the sigil the player wears.";
    }

    @Override
    public List<String> getCategories() {
        return List.of("sigil", "player_info");
    }

    @Override
    String answer(UUID playerUuid) {
        return port.activeSigil(playerUuid).map(code -> "Worn sigil: " + code).orElse("You wear no sigil.");
    }
}
