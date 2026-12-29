package io.github.mcoriax.mcidentitysigils.common.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** The default backend: a local file. */
public class SQLiteDB extends AbstractSqlSigilDB {

    private final String file;

    /** @param file The path of the database file. */
    public SQLiteDB(String file) {
        super(1, "MCIdentitySigils-SQLite");
        this.file = file;
    }

    @Override
    protected Connection openConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:" + file);
    }

    @Override
    protected String upsertSql() {
        return "INSERT INTO identity_equipped_sigils (player_uuid, sigil_code) VALUES (?, ?) "
            + "ON CONFLICT (player_uuid) DO UPDATE SET sigil_code = excluded.sigil_code";
    }
}
