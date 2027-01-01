package io.github.mcoriax.mcidentitysigils.common.db;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import io.github.mcoriax.mcidentity.common.db.DatabaseWorker;
import io.github.mcoriax.mcidentitysigils.api.db.IMCIdentitySigilsDB;
import org.bson.Document;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/** The MongoDB backend: one document per player. */
public class MongoDB implements IMCIdentitySigilsDB {

    private final MongoClient client;
    private final MongoCollection<Document> equipped;
    private final DatabaseWorker worker = new DatabaseWorker(4, "MCIdentitySigils-MongoDB",
        Logger.getLogger(MongoDB.class.getName()), RuntimeException.class);

    public MongoDB(String uri, String database) {
        this.client = MongoClients.create(MongoClientSettings.builder()
            .applyToSocketSettings(socket -> socket.readTimeout(30, TimeUnit.SECONDS))
            .applyConnectionString(new ConnectionString(uri)).build());
        this.equipped = client.getDatabase(database).getCollection("identity_equipped_sigils");
    }

    @Override
    public CompletableFuture<Void> initializeSchema() {
        // The player is the _id, which MongoDB indexes by itself; a read checks the connection.
        return worker.write(() -> equipped.find().first());
    }

    @Override
    public CompletableFuture<Optional<String>> getEquippedSigil(UUID playerUuid) {
        return worker.readOrThrow(() -> Optional.ofNullable(equipped.find(Filters.eq("_id", playerUuid.toString())).first())
            .map(document -> document.getString("sigil_code")));
    }

    @Override
    public CompletableFuture<Void> setEquippedSigil(UUID playerUuid, String code) {
        return worker.write(() -> {
            if (code == null) {
                equipped.deleteOne(Filters.eq("_id", playerUuid.toString()));
            } else {
                equipped.updateOne(Filters.eq("_id", playerUuid.toString()), Updates.set("sigil_code", code),
                    new UpdateOptions().upsert(true));
            }
        });
    }

    @Override
    public void shutdown() {
        worker.shutdown();
        client.close();
    }
}
