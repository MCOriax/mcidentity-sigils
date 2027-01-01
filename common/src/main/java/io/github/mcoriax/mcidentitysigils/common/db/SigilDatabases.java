package io.github.mcoriax.mcidentitysigils.common.db;

import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;

import java.util.Locale;
import java.util.Map;

/** Picks the backend named by {@code database.type}. */
public final class SigilDatabases {

    private SigilDatabases() {
    }

    /**
     * @param type    The backend, such as {@code sqlite}.
     * @param options Its connection options.
     * @return The backend.
     * @throws IllegalArgumentException When the type is unknown.
     */
    public static IMCIdentitySigilsDB create(String type, Map<String, Object> options) {
        String normalized = type == null ? "" : type.trim().toLowerCase(Locale.ROOT);
        return switch (normalized) {
            case "", "sqlite" -> new SQLiteDB(text(options, "file", "mcidentitysigils.db"));
            case "mysql", "mariadb" -> new MySQLDB(text(options, "host", "localhost"), port(options, 3306),
                text(options, "database", "mcidentitysigils"), text(options, "username", "root"),
                text(options, "password", ""), Boolean.parseBoolean(text(options, "ssl", "false")));
            case "postgresql", "postgres" -> new PostgreSQLDB(text(options, "host", "localhost"), port(options, 5432),
                text(options, "database", "mcidentitysigils"), text(options, "username", "postgres"),
                text(options, "password", ""), Boolean.parseBoolean(text(options, "ssl", "false")));
            case "mongodb", "mongo" -> new MongoDB(text(options, "uri", "mongodb://localhost:27017"),
                text(options, "database", "mcidentitysigils"));
            default -> throw new IllegalArgumentException("Unknown database type: " + type);
        };
    }

    private static String text(Map<String, Object> options, String key, String fallback) {
        Object value = options.get(key);
        return value == null ? fallback : value.toString();
    }

    private static int port(Map<String, Object> options, int fallback) {
        return options.get("port") instanceof Number number ? number.intValue() : fallback;
    }
}
