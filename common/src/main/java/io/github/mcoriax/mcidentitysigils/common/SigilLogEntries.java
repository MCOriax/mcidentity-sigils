package io.github.mcoriax.mcidentitysigils.common;

import io.github.mcengine.mclibs.common.log.LogDraft;

import java.util.UUID;

/** What a call of the storage changed, for the log of MCLibs. */
public final class SigilLogEntries {

    private SigilLogEntries() {
    }

    /**
     * @param method    The function of the storage.
     * @param arguments What it was called with.
     * @param answer    What it answered.
     * @return What changed, or null when the call only reads.
     */
    public static LogDraft describe(String method, Object[] arguments, Object answer) {
        if (!method.equals("setEquippedSigil")) {
            return null;
        }
        return LogDraft.activity(arguments[1] == null ? "sigil.removed" : "sigil.worn")
            .player((UUID) arguments[0]).with("sigil", arguments[1]);
    }
}
