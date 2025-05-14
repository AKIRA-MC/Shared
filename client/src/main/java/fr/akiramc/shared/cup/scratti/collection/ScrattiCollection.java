package fr.akiramc.shared.cup.scratti.collection;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.cup.scratti.ScrattiTeam;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.ClientProfile;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class ScrattiCollection extends MongoCollection {
    public ScrattiCollection(MongoHandler mongoHandler) {
        super("scratti_cup", mongoHandler);
    }

    public Mono<ScrattiTeam> loadTeam(String name) {
        return findOne(ScrattiTeam.class, Filters.eq("name", name));
    }

    public Mono<Boolean> hasTeam(String name) {
        return count(Filters.eq("name", name)).map(count -> count > 0);
    }

    public Mono<UpdateResult> saveTeam(ScrattiTeam scrattiTeam) {
        return replace(Filters.eq("name", scrattiTeam.getName()), scrattiTeam, true);
    }

    public Mono<Document> removeTeam(String name) {
        return delete(Filters.eq("name", name));
    }
}
