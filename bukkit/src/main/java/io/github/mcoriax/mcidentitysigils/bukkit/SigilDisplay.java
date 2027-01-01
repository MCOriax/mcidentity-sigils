package io.github.mcoriax.mcidentitysigils.bukkit;

import io.github.mcoriax.mcidentity.api.display.IdentityDisplay;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import org.bukkit.ChatColor;

import java.util.Optional;
import java.util.UUID;

/** Puts the worn sigil before the name of a player. */
final class SigilDisplay implements IdentityDisplay {

    private final MCIdentitySigilsProvider provider;

    SigilDisplay(MCIdentitySigilsProvider provider) {
        this.provider = provider;
    }

    @Override
    public Optional<String> namePrefix(UUID playerUuid) {
        return provider.getActiveSigil(playerUuid).flatMap(provider::getSigil).map(Sigil::displayName)
            .map(name -> ChatColor.GRAY + "[" + ChatColor.LIGHT_PURPLE + name + ChatColor.GRAY + "]");
    }
}
