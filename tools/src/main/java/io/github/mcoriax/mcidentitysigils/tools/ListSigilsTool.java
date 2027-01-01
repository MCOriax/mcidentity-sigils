package io.github.mcoriax.mcidentitysigils.tools;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/** Lists the sigils of the server. */
public final class ListSigilsTool extends PlayerSigilTool {

    public ListSigilsTool(SigilToolPort port) {
        super(port);
    }

    @Override
    public String getName() {
        return "list_sigils";
    }

    @Override
    public String getDescription() {
        return "List the sigils of this server.";
    }

    @Override
    public List<String> getCategories() {
        return List.of("sigil", "server_info");
    }

    @Override
    String answer(UUID playerUuid) {
        return port.sigils().isEmpty() ? "No sigil is registered." : port.sigils().stream()
            .map(sigil -> sigil.code() + " (" + sigil.displayName() + ")").collect(Collectors.joining(", "));
    }
}
