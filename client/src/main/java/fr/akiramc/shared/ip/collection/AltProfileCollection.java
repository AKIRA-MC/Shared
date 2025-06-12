package fr.akiramc.shared.ip.collection;

import com.mongodb.client.model.Filters;
import fr.akiramc.shared.ip.profile.ClientAltProfile;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class AltProfileCollection extends MongoCollection {
    public AltProfileCollection(MongoHandler mongoHandler) {
        super("alt_profiles", mongoHandler);
    }

    public Mono<Void> saveAltProfile(ClientAltProfile altProfile) {
        return replace(Filters.eq("_id", altProfile.getUniqueId().toString()), altProfile, true)
                .then();
    }

    public Mono<ClientAltProfile> loadAltProfile(UUID uniqueId) {
        return findOne(ClientAltProfile.class, Filters.eq("_id", uniqueId.toString()));
    }
}
