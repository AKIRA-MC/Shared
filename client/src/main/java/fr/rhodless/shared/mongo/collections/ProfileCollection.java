package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.profile.ClientProfile;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class ProfileCollection extends MongoCollection {
    public ProfileCollection(MongoHandler mongoHandler) {
        super("profiles", mongoHandler);
    }

    public Mono<ClientProfile> loadProfile(UUID uuid) {
        return findOne(ClientProfile.class, Filters.eq("_id", uuid.toString()));
    }

    public Mono<ClientProfile> loadProfileByName(String name) {
        return findOne(ClientProfile.class, Filters.eq(equalsIgnoreCase("name", name)));
    }

    public Mono<Boolean> hasProfile(UUID uuid) {
        return count(Filters.eq("_id", uuid.toString())).map(count -> count > 0);
    }

    public Mono<UpdateResult> saveProfile(ClientProfile clientProfile) {
        return replace(Filters.eq("_id", clientProfile.getUniqueId().toString()), clientProfile, true);
    }
}
