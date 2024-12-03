package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.mode.ClientMode;
import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.mode.ClientModeType;
import fr.akiramc.shared.mode.ModeType;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ModeCollection extends MongoCollection {
    
    public ModeCollection(MongoHandler mongoHandler) {
        super("modes", mongoHandler);
    }

    public Mono<UpdateResult> saveMode(Mode mode) {
        return replace(Filters.eq("_id", mode.getId().toLowerCase()), mode, true);
    }

    public Mono<Document> deleteMode(String id) {
        return delete(Filters.eq("_id", id.toLowerCase()));
    }

    public Flux<ClientMode> loadModes() {
        return Flux.from(collection.find()).mapNotNull(document -> {
            ClientModeType modeType = ClientModeType.fromName(document.getString("type"));

            if (modeType == ClientModeType.NONE) {
                return null;
            }

            return GSON.fromJson(document.toJson(), modeType.getClientModeClass());
        });
    }
}
