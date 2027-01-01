package io.github.mcoriax.mcidentitysigils.bukkit;

/** Every setting of this plugin with its default. The database of MCLibs holds what differs. */
public final class DefaultSettings {

    /** YAML with a comment above each setting, which the AI reads. */
    public static final String YAML = """
        # The sigils of this server, each a block with its code as the key. A code holds letters, digits, _ and -.
        # For example "sigils.pride" with the value {"display_name": "Pride"}. A change counts after a restart.
        sigils: {}

        # Storage of the worn sigils.
        # type: sqlite (default, zero configuration local file), mysql, postgresql,
        # or mongodb. The central server does not store sigils.
        database:
          type: sqlite
          sqlite:
            # File name inside the plugin data folder
            file: "mcidentitysigils.db"
          mysql:
            host: "localhost"
            port: 3306
            database: "mcidentitysigils"
            username: "root"
            password: "password"
            # false encrypts the connection when the server can. true also refuses a server
            # without a valid certificate for the host above; use it for a remote database.
            ssl: false
          postgresql:
            host: "localhost"
            port: 5432
            database: "mcidentitysigils"
            username: "postgres"
            password: "password"
            # As for mysql.
            ssl: false
          mongodb:
            uri: "mongodb://localhost:27017"
            database: "mcidentitysigils"
        """;

    private DefaultSettings() {
    }
}
