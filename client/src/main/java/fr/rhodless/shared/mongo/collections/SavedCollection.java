package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

public class SavedCollection extends MongoCollection {

    public SavedCollection(MongoHandler mongoHandler) {
        super("saves", mongoHandler);
    }


    public Mono<InsertOneResult> saveConfiguration(String id, Object obj) {
        return this.insert(obj);
    }

    public Mono<Document> deleteSavedConfiguration(String id) {
        return this.delete(Filters.eq("_id", id));
    }

    public Mono<UpdateResult> updateSavedConfiguration(String id, Object obj) {
        return this.replace(Filters.eq("_id", id), obj);
    }



}
