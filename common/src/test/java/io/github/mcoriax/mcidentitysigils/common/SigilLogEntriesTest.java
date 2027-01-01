package io.github.mcoriax.mcidentitysigils.common;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class SigilLogEntriesTest {

    @Test
    void onlyAChangeIsLogged() {
        UUID player = UUID.randomUUID();
        assertNotNull(SigilLogEntries.describe("setEquippedSigil", new Object[] {player, "pride"}, null));
        assertNotNull(SigilLogEntries.describe("setEquippedSigil", new Object[] {player, null}, null));
        assertNull(SigilLogEntries.describe("getEquippedSigil", new Object[] {player}, null));
    }
}
