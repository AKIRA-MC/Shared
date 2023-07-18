package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.guild.ClientGuild;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class GuildCollection extends MongoCollection {
    public GuildCollection(MongoHandler mongoHandler) {
        super("guilds", mongoHandler);
    }

    public Mono<ClientGuild> loadGuild(UUID id) {
        return findOne(ClientGuild.class, Filters.eq("_id", id.toString()));
    }

    public Mono<UpdateResult> saveGuild(ClientGuild clientGuild) {
        return replace(Filters.eq("_id", clientGuild.getId().toString()), clientGuild, true);
    }

    public Mono<Document> deleteGuild(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
