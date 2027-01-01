package io.github.mcoriax.mcidentitysigils.bukkit;

import org.bukkit.plugin.java.JavaPlugin;

/** The class the server calls. */
public final class MCIdentitySigilsPlugin extends JavaPlugin {

    private MCIdentitySigilsLifecycle lifecycle;

    @Override
    public void onEnable() {
        lifecycle = new MCIdentitySigilsLifecycle(this);
        lifecycle.start();
    }

    @Override
    public void onDisable() {
        lifecycle.stop();
    }
}
