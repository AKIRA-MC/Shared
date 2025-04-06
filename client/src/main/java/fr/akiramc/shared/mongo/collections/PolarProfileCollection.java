package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.polar.PolarProfile;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class PolarProfileCollection extends MongoCollection {
    public PolarProfileCollection(MongoHandler mongoHandler) {
        super("polar_profiles", mongoHandler);
    }

    public Mono<PolarProfile> loadProfile(UUID uuid) {
        return findOne(PolarProfile.class, Filters.eq("_id", uuid.toString()));
    }

    public Mono<Boolean> hasProfile(UUID uuid) {
        return count(Filters.eq("_id", uuid.toString())).map(count -> count > 0);
    }

    public Mono<UpdateResult> saveProfile(PolarProfile clientProfile) {
        return replace(Filters.eq("_id", clientProfile.getUniqueId().toString()), clientProfile, true);
    }
}
