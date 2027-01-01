package io.github.mcoriax.mcidentitysigils.common;

import io.github.mcengine.mclibs.api.agent.AgentAccess;
import io.github.mcoriax.mcidentitysigils.api.model.Sigil;
import io.github.mcoriax.mcidentitysigils.common.db.SQLiteDB;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class MCIdentitySigilsProviderTest {

    @TempDir
    Path folder;

    @Test
    void theWornSigilIsStoredReplacedAndTakenOff() {
        SQLiteDB database = new SQLiteDB(folder.resolve("sigils.db").toString());
        database.initializeSchema().join();
        MCIdentitySigilsProvider provider = new MCIdentitySigilsProvider(database, mock(AgentAccess.class));
        UUID player = UUID.randomUUID();
        provider.loadSession(player).join();

        provider.setActiveSigil(player, "Wrath").join();
        provider.setActiveSigil(player, "pride").join();
        assertEquals(Optional.of("pride"), provider.getActiveSigil(player));
        assertEquals(Optional.of("pride"), provider.loadActiveSigil(player).join());

        provider.clearActiveSigil(player).join();
        assertEquals(Optional.empty(), provider.loadActiveSigil(player).join());
        provider.removeSession(player);
        database.shutdown();
    }

    @Test
    void theFirstSigilOfACodeIsKeptAndABadCodeIsRefused() {
        MCIdentitySigilsProvider provider =
            new MCIdentitySigilsProvider(new SQLiteDB("unused"), mock(AgentAccess.class));
        assertTrue(provider.registerSigil(new Sigil("Pride", "Pride")));
        assertFalse(provider.registerSigil(new Sigil("pride", "Other")));
        assertEquals("Pride", provider.getSigil("PRIDE").orElseThrow().displayName());
        assertThrows(IllegalArgumentException.class, () -> new Sigil("a.*", "x"));
    }
}
