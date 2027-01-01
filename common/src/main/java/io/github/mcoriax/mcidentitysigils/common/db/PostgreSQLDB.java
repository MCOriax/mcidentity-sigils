package io.github.mcoriax.mcidentitysigils.common.db;

import io.github.mcengine.mclibs.common.MCLibsProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** The PostgreSQL backend. */
public class PostgreSQLDB extends AbstractSqlSigilDB {

    private final String url;
    private final String username;
    private final String password;

    public PostgreSQLDB(String host, int port, String database, String username, String password, boolean verifyTls) {
        super(4, "MCIdentitySigils-PostgreSQL");
        this.url = MCLibsProvider.postgresqlUrl(host, port, database, verifyTls);
        this.username = username;
        this.password = password;
    }

    @Override
    protected Connection openConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    protected String upsertSql() {
        return "INSERT INTO identity_equipped_sigils (player_uuid, sigil_code) VALUES (?, ?) "
            + "ON CONFLICT (player_uuid) DO UPDATE SET sigil_code = excluded.sigil_code";
    }
}
