package io.github.mcoriax.mcidentitysigils.bukkit;

import io.github.mcengine.mclibs.api.agent.AgentAccess;
import io.github.mcengine.mclibs.api.agent.AgentTool;
import io.github.mcengine.mclibs.bukkit.agent.AgentCommands;
import io.github.mcengine.mclibs.bukkit.agent.AgentServices;
import io.github.mcengine.mclibs.bukkit.agent.AgentsConfig;
import io.github.mcengine.mclibs.bukkit.log.PluginLogs;
import io.github.mcengine.mclibs.bukkit.scheduler.PlatformScheduler;
import io.github.mcengine.mclibs.bukkit.scheduler.PlatformSchedulers;
import io.github.mcengine.mclibs.bukkit.settings.PluginSettings;
import io.github.mcengine.mclibs.bukkit.version.PluginVersions;
import io.github.mcoriax.mcidentity.bukkit.config.DatabaseOptions;
import io.github.mcoriax.mcidentity.bukkit.storage.StorageRetry;
import io.github.mcoriax.mcidentity.common.MCIdentityProvider;
import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;
import io.github.mcoriax.mcidentitysigils.bukkit.bridge.mcagents.BukkitSigilToolPort;
import io.github.mcoriax.mcidentitysigils.bukkit.commands.SigilCommand;
import io.github.mcoriax.mcidentitysigils.bukkit.commands.SigilTabCompleter;
import io.github.mcoriax.mcidentitysigils.bukkit.listeners.SigilSessionListener;
import io.github.mcoriax.mcidentitysigils.bukkit.permission.Permissions;
import io.github.mcoriax.mcidentitysigils.common.MCIdentitySigilsProvider;
import io.github.mcoriax.mcidentitysigils.common.SigilLogEntries;
import io.github.mcoriax.mcidentitysigils.common.db.SigilDatabases;
import io.github.mcoriax.mcidentitysigils.tools.GetMySigilTool;
import io.github.mcoriax.mcidentitysigils.tools.ListSigilsTool;
import io.github.mcoriax.mcidentitysigils.tools.SigilChangeTools;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

/** Owns the start and stop order. */
final class MCIdentitySigilsLifecycle {

    private final JavaPlugin plugin;

    private StorageRetry storage;
    private IMCIdentitySigilsDB database;
    private MCIdentityProvider identity;
    private SigilDisplay display;

    MCIdentitySigilsLifecycle(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    void start() {
        try {
            Class.forName("io.github.mcoriax.mcidentity.api.display.IdentityDisplay");
        } catch (ClassNotFoundException e) {
            plugin.getLogger().severe("MCIdentity 9.0.0 or newer is required. Disabling...");
            plugin.getServer().getPluginManager().disablePlugin(plugin);
            return;
        }
        PluginSettings.load(plugin, DefaultSettings.YAML);
        AgentAccess agents = AgentsConfig.access(plugin);
        identity = plugin.getServer().getServicesManager().load(MCIdentityProvider.class);
        PlatformScheduler scheduler = PlatformSchedulers.create(plugin);
        if (identity == null || !startStorage(scheduler)) {
            plugin.getLogger().severe("MCIdentity or the storage is not ready. Disabling...");
            plugin.getServer().getPluginManager().disablePlugin(plugin);
            return;
        }
        MCIdentitySigilsProvider provider = new MCIdentitySigilsProvider(database, agents);
        SigilConfigLoader.load(plugin.getConfig().getConfigurationSection("sigils"), provider, plugin.getLogger());

        display = new SigilDisplay(provider);
        identity.registerDisplay(display);

        PluginCommand command = plugin.getCommand("sigil");
        command.setExecutor(new SigilCommand(provider, scheduler, identity::refreshDisplay, plugin.getLogger()));
        command.setTabCompleter(new SigilTabCompleter(provider));
        PluginVersions.enable(plugin, "sigil", Permissions.VERSION);
        AgentCommands.enable(plugin, "sigil", "mcoriax.mcidentity.sigil.command");
        PluginLogs.enable(plugin, "sigil", "mcoriax.mcidentity.sigil.command");

        SigilSessionListener sessions = new SigilSessionListener(provider, identity::refreshDisplay, plugin.getLogger());
        plugin.getServer().getPluginManager().registerEvents(sessions, plugin);
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            sessions.load(player.getUniqueId());
        }
        BukkitSigilToolPort port = new BukkitSigilToolPort(plugin.getServer(), provider, identity::refreshDisplay);
        List<AgentTool> tools = new ArrayList<>(SigilChangeTools.all(port));
        tools.add(new GetMySigilTool(port));
        tools.add(new ListSigilsTool(port));
        AgentServices.register(plugin, tools);
        plugin.getServer().getServicesManager().register(
            MCIdentitySigilsProvider.class, provider, plugin, ServicePriority.Normal);
    }

    void stop() {
        plugin.getServer().getServicesManager().unregisterAll(plugin);
        if (display != null) {
            identity.unregisterDisplay(display);
        }
        if (storage != null) {
            storage.stop();
        }
        if (database != null) {
            database.shutdown();
        }
    }

    private boolean startStorage(PlatformScheduler scheduler) {
        String type = plugin.getConfig().getString("database.type", "sqlite");
        try {
            database = PluginLogs.of(plugin).observe(IMCIdentitySigilsDB.class, SigilDatabases.create(type,
                DatabaseOptions.read(plugin.getConfig(), plugin.getDataFolder(), type, "mcidentitysigils.db")),
                SigilLogEntries::describe);
        } catch (IllegalArgumentException e) {
            plugin.getLogger().severe(e.getMessage());
            return false;
        }
        storage = new StorageRetry(scheduler, plugin.getLogger(), type, "created the sigil schema",
            database::initializeSchema);
        storage.start();
        return true;
    }
}
