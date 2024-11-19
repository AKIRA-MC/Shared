package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.errata.ErrataProfile;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class ErrataProfileCollection extends MongoCollection {
    public ErrataProfileCollection(MongoHandler mongoHandler) {
        super("errata_profiles", mongoHandler);
    }

    public Mono<ErrataProfile> loadProfile(UUID uuid) {
        return findOne(ErrataProfile.class, Filters.eq("_id", uuid.toString()));
    }

    public Mono<Boolean> hasProfile(UUID uuid) {
        return count(Filters.eq("_id", uuid.toString())).map(count -> count > 0);
    }

    public Mono<UpdateResult> saveProfile(ErrataProfile clientProfile) {
        return replace(Filters.eq("_id", clientProfile.getUniqueId().toString()), clientProfile, true);
    }
}
