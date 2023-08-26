package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.antivpn.ClientVPNResult;
import fr.akiramc.shared.antivpn.IPType;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static fr.akiramc.shared.antivpn.ClientAntiVPNHandler.BYPASS_KEY;

public class WhitelistedPlayersCollection extends MongoCollection {
    public WhitelistedPlayersCollection(MongoHandler mongoHandler) {
        super("whitelisted_players", mongoHandler);
    }

    public Mono<UpdateResult> savePlayer(UUID player) {
        return replace(Filters.eq("_id", player.toString()), player);
    }

    public Mono<Document> removePlayer(UUID player) {
        return delete(Filters.eq("_id", player.toString()));
    }
}
