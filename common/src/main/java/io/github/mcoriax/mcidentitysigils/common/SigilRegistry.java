package io.github.mcoriax.mcidentitysigils.common;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** The sigils of this server, from the settings and from other plugins. */
final class SigilRegistry {

    private final Map<String, Sigil> sigils = new ConcurrentHashMap<>();

    boolean register(Sigil sigil) {
        return sigils.putIfAbsent(sigil.code(), sigil) == null;
    }

    Optional<Sigil> get(String code) {
        return Optional.ofNullable(sigils.get(Sigil.normalize(code)));
    }

    Collection<Sigil> all() {
        return sigils.values().stream().sorted((a, b) -> a.code().compareTo(b.code())).toList();
    }
}
