package io.github.mcoriax.mcidentitysigils.api.model;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * A sigil a player can wear.
 *
 * @param code        The unique code, in lower case: letters, digits, {@code _} and {@code -}.
 * @param displayName The name players see.
 */
public record Sigil(String code, String displayName) {

    private static final Pattern CODE = Pattern.compile("[a-z0-9_-]{1,64}");

    /**
     * Folds the code to lower case and checks both values.
     *
     * @throws IllegalArgumentException When the code has another character, or the name is blank.
     */
    public Sigil {
        code = normalize(code);
        if (displayName == null || displayName.isBlank()) {
            throw new IllegalArgumentException("the display name of " + code + " is blank");
        }
    }

    /**
     * Folds a code to the form it is stored in.
     *
     * @param code The code as given.
     * @return The code without outer spaces, in lower case.
     * @throws IllegalArgumentException When it is null or has a character a code cannot hold.
     */
    public static String normalize(String code) {
        String folded = code == null ? "" : code.trim().toLowerCase(Locale.ROOT);
        if (!CODE.matcher(folded).matches()) {
            throw new IllegalArgumentException("not a sigil code: " + code);
        }
        return folded;
    }
}
