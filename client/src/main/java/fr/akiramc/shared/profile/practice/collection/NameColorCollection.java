package fr.akiramc.shared.profile.practice.collection;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.practice.name.ProfileNameColor;
import fr.akiramc.shared.util.chat.SharedColor;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class NameColorCollection extends MongoCollection {
    public NameColorCollection(MongoHandler mongoHandler) {
        super("name_colors", mongoHandler);
    }

    public Mono<UpdateResult> saveNameColor(UUID uniqueId, SharedColor color) {
        return replace(Filters.eq("_id", uniqueId.toString()), new ProfileNameColor(uniqueId, color), true);
    }
}
