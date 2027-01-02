package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcengine.mclibs.api.agent.AgentTool;
import io.github.mcengine.mclibs.api.agent.ToolCaller;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The tools that change sigils: a player's own wear and unwear, and the operator tools that name a player, which the
 * server can also run as a reward.
 */
public final class SigilChangeTools {

    private static final String PLAYER =
        "\"player\":{\"type\":\"string\",\"description\":\"Name or UUID of an online player\"}";
    private static final String CODE = "\"code\":{\"type\":\"string\",\"description\":\"Sigil code\"}";

    private SigilChangeTools() {
    }

    public static List<AgentTool> all(SigilToolPort port) {
        return List.of(
            new SigilChangeTool("wear_sigil", "Make the calling player wear a sigil.", schema(CODE, "\"code\""),
                List.of("sigil"), true, (arguments, caller) -> {
                    UUID self = self(port, caller);
                    String code = text(arguments, "code");
                    if (self == null) {
                        return done("Error: wear_sigil is only available to an in-game player.");
                    }
                    return port.mayWear(self, code) ? port.wear(self, code) : done("Error: you may not wear that sigil.");
                }),
            new SigilChangeTool("unwear_sigil", "Take off the calling player's sigil.", schema("", ""),
                List.of("sigil"), true, (arguments, caller) -> {
                    UUID self = self(port, caller);
                    return self == null ? done("Error: unwear_sigil is only available to an in-game player.")
                        : port.wear(self, null);
                }),
            new SigilChangeTool("set_player_sigil", "Give a player a sigil to wear, or take it off with the code clear.",
                schema(PLAYER + "," + CODE, "\"player\",\"code\""), List.of("sigil", AgentTool.REWARD_CATEGORY), true,
                (arguments, caller) -> {
                    String code = text(arguments, "code");
                    UUID player = port.findOnline(text(arguments, "player")).orElse(null);
                    return player == null ? done("Error: that player is not online.")
                        : port.wear(player, code.equalsIgnoreCase("clear") ? null : code);
                }),
            new SigilChangeTool("get_player_sigil", "Read the sigil a named player wears.",
                schema(PLAYER, "\"player\""), List.of("sigil", "player_info"), false, (arguments, caller) -> {
                    UUID player = port.findOnline(text(arguments, "player")).orElse(null);
                    return done(player == null ? "Error: that player is not online."
                        : port.activeSigil(player).map(code -> "Worn sigil: " + code).orElse("That player wears no sigil."));
                }));
    }

    private static UUID self(SigilToolPort port, ToolCaller caller) {
        return caller.playerUuid().filter(port::isOnlinePlayer).orElse(null);
    }

    private static CompletableFuture<String> done(String answer) {
        return CompletableFuture.completedFuture(answer);
    }

    /** A missing argument throws, which the tool answers with its error. */
    private static String text(Map<String, Object> arguments, String name) {
        Object value = arguments.get(name);
        if (value == null || value.toString().isBlank()) {
            throw new IllegalArgumentException("missing " + name);
        }
        return value.toString().trim();
    }

    private static String schema(String properties, String required) {
        return "{\"type\":\"object\",\"properties\":{" + properties + "},\"required\":[" + required
            + "],\"additionalProperties\":false}";
    }
}
