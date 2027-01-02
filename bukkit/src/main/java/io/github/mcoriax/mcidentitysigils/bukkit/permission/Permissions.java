package io.github.mcoriax.mcidentitysigils.bukkit.permission;

import org.bukkit.permissions.Permissible;

/** The permission nodes. */
public final class Permissions {

    public static final String ROOT = "mcoriax.mcidentity.sigil";
    public static final String HELP = ROOT + ".command.help";
    public static final String LIST = ROOT + ".command.list";
    public static final String WEAR = ROOT + ".command.wear";
    public static final String UNWEAR = ROOT + ".command.unwear";
    public static final String CHECK = ROOT + ".command.check";
    public static final String VERSION = ROOT + ".command.version";
    /** Naming another player; operators only by default. */
    public static final String CHECK_OTHERS = ROOT + ".command.check.others";
    public static final String WEAR_OTHERS = ROOT + ".command.wear.others";
    public static final String UNWEAR_OTHERS = ROOT + ".command.unwear.others";
    public static final String EVERY_SIGIL = ROOT + ".wear.*";

    private Permissions() {
    }

    /** @return Whether the player may wear this sigil. */
    public static boolean mayWear(Permissible player, String code) {
        return player.hasPermission(EVERY_SIGIL) || player.hasPermission(ROOT + ".wear." + code);
    }
}
