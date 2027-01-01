package io.github.mcoriax.mcidentitysigils.bukkit;

import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.configuration.ConfigurationSection;

import java.util.logging.Logger;

/** Registers the sigils of the {@code sigils} setting. */
final class SigilConfigLoader {

    private SigilConfigLoader() {
    }

    static void load(ConfigurationSection sigils, MCIdentitySigilsProvider provider, Logger logger) {
        if (sigils == null) {
            return;
        }
        for (String code : sigils.getKeys(false)) {
            try {
                if (!provider.registerSigil(new Sigil(code, sigils.getString(code + ".display_name", code)))) {
                    logger.warning("The sigil " + code + " is named twice; the first one is kept.");
                }
            } catch (IllegalArgumentException e) {
                logger.warning("Skipped a sigil: " + e.getMessage());
            }
        }
    }
}
