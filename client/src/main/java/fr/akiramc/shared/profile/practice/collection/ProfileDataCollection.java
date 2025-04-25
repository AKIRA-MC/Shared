package fr.akiramc.shared.profile.practice.collection;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.practice.WrapperProfileData;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class ProfileDataCollection extends MongoCollection {
    public ProfileDataCollection(MongoHandler mongoHandler) {
        super("practice_profiles", mongoHandler);
    }

    public Mono<WrapperProfileData> loadProfileData(UUID uniqueId) {
        return Mono.from(collection.find(Filters.eq("_id", uniqueId.toString())))
                .map(document -> GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), WrapperProfileData.class));
    }

    public Mono<UpdateResult> saveProfileData(WrapperProfileData profileData) {
        return Mono.from(collection.replaceOne(Filters.eq("_id", profileData.getUniqueId().toString()),
                Document.parse(GSON.toJson(profileData)), new ReplaceOptions().upsert(true)));
    }
}
