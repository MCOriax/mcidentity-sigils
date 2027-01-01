package io.github.mcoriax.mcidentitysigils.bukkit.commands;

/** One subcommand of /sigil, with the node it needs. */
record SigilAction(String name, String permission, String usage, String description, Runner runner) {

    interface Runner {
        void run(org.bukkit.command.CommandSender sender, String[] args);
    }
}
