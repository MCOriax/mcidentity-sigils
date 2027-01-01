package io.github.mcoriax.mcidentitysigils.common.db;

import io.github.mcoriax.mcidentity.common.db.DatabaseWorker;
import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

/** The queries the SQL backends share; each backend adds its connection and its upsert. */
public abstract class AbstractSqlSigilDB implements IMCIdentitySigilsDB {

    private static final String SCHEMA = "CREATE TABLE IF NOT EXISTS identity_equipped_sigils "
        + "(player_uuid VARCHAR(36) NOT NULL PRIMARY KEY, sigil_code VARCHAR(64) NOT NULL)";

    private final DatabaseWorker worker;

    protected AbstractSqlSigilDB(int poolSize, String poolName) {
        this.worker = new DatabaseWorker(poolSize, poolName,
            Logger.getLogger(AbstractSqlSigilDB.class.getName()), SQLException.class);
    }

    /** @return A new connection, which the caller closes. */
    protected abstract Connection openConnection() throws SQLException;

    /** @return The insert or update of a row, with the player and the code as parameters. */
    protected abstract String upsertSql();

    @Override
    public CompletableFuture<Void> initializeSchema() {
        return worker.write(() -> update(SCHEMA));
    }

    @Override
    public CompletableFuture<Optional<String>> getEquippedSigil(UUID playerUuid) {
        return worker.readOrThrow(() -> {
            try (Connection connection = openConnection();
                 PreparedStatement statement = connection.prepareStatement(
                     "SELECT sigil_code FROM identity_equipped_sigils WHERE player_uuid = ?")) {
                statement.setString(1, playerUuid.toString());
                try (ResultSet rows = statement.executeQuery()) {
                    return rows.next() ? Optional.of(rows.getString(1)) : Optional.empty();
                }
            }
        });
    }

    @Override
    public CompletableFuture<Void> setEquippedSigil(UUID playerUuid, String code) {
        return worker.write(() -> {
            if (code == null) {
                update("DELETE FROM identity_equipped_sigils WHERE player_uuid = ?", playerUuid.toString());
            } else {
                update(upsertSql(), playerUuid.toString(), code);
            }
        });
    }

    private void update(String sql, String... values) throws SQLException {
        try (Connection connection = openConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; i < values.length; i++) {
                statement.setString(i + 1, values[i]);
            }
            statement.executeUpdate();
        }
    }

    @Override
    public void shutdown() {
        worker.shutdown();
    }
}
