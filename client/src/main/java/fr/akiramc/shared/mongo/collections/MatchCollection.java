package fr.akiramc.shared.mongo.collections;

import com.google.gson.reflect.TypeToken;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import com.mongodb.reactivestreams.client.FindPublisher;
import fr.akiramc.shared.API;
import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.match.data.ClientMatchData;
import fr.akiramc.shared.mode.statistics.ModeStatistics;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.Profile;
import org.bson.Document;
import org.bson.conversions.Bson;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import javax.annotation.Nullable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

public class MatchCollection extends MongoCollection {

    public MatchCollection(MongoHandler mongoHandler) {
        super("match", mongoHandler);
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findMatches(List<UUID> ids) {
        FindPublisher<Document> req = collection.find(Filters.in("_id", ids.stream().map(UUID::toString).toList()));

        return Flux.from(req).mapNotNull(document -> {
            Mode mode = API.getModeHandler().getMode(document.getString("modeId"));
            if (mode == null) {
                return null;
            }

            ModeStatistics modeStatistics = mode.getStatistics();
            Class<? extends Match> matchClass = modeStatistics.getMatchClass();

            if (!modeStatistics.isEnable() || matchClass == null) {
                return null;
            }

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findMatches() {
        FindPublisher<Document> req = collection.find();

        return Flux.from(req).doOnError(Throwable::printStackTrace).mapNotNull(document -> {
            Mode mode = API.getModeHandler().getMode(document.getString("modeId"));
            if (mode == null) {
                return null;
            }

            ModeStatistics modeStatistics = mode.getStatistics();
            Class<? extends Match> matchClass = modeStatistics.getMatchClass();

            if (!modeStatistics.isEnable() || matchClass == null) {
                return null;
            }

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findMatches(Profile profile) {
        Bson query = Filters.exists("match.profiles." + profile.getUniqueId().toString(), true);

        return Flux.from(collection.find(query)).doOnError(Throwable::printStackTrace).mapNotNull(document -> {
            Mode mode = API.getModeHandler().getMode(document.getString("modeId"));
            if (mode == null) {
                return null;
            }

            ModeStatistics modeStatistics = mode.getStatistics();
            Class<? extends Match> matchClass = modeStatistics.getMatchClass();

            if (!modeStatistics.isEnable() || matchClass == null) {
                return null;
            }

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<Long> countMatches(Profile profile, @Nullable Mode mode) {
        Bson query = Filters.and(
                Filters.exists("match.profiles." + profile.getUniqueId().toString(), true),
                mode == null ? Filters.empty() : Filters.eq("modeId", mode.getId())
        );

        return Mono.from(collection.countDocuments(query)).doOnError(Throwable::printStackTrace);
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findMatches(Profile profile, @Nullable Mode filteredMode, boolean reversed, int limit, int skip) {
        Bson query = Filters.and(
                Filters.exists("match.profiles." + profile.getUniqueId().toString(), true),
                filteredMode == null ? Filters.empty() : Filters.eq("modeId", filteredMode.getId())
        );

        return Flux.from(collection.find(query).skip(skip).limit(limit).sort(Filters.eq("time", reversed ? 1 : -1)))

                .doOnError(Throwable::printStackTrace).mapNotNull(document -> {
            Mode mode = API.getModeHandler().getMode(document.getString("modeId"));
            if (mode == null) {
                return null;
            }

            ModeStatistics modeStatistics = mode.getStatistics();
            Class<? extends Match> matchClass = modeStatistics.getMatchClass();

            if (!modeStatistics.isEnable() || matchClass == null) {
                return null;
            }

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<ClientMatchData<? extends ClientMatch>> loadMatch(UUID id) {
        FindPublisher<Document> req = collection.find(Filters.eq("_id", id.toString()));

        return Mono.from(req.first()).mapNotNull(document -> {
            Mode mode = API.getModeHandler().getMode(document.getString("modeId"));
            if (mode == null) {
                return null;
            }

            ModeStatistics modeStatistics = mode.getStatistics();
            Class<? extends Match> matchClass = modeStatistics.getMatchClass();

            if (!modeStatistics.isEnable() || matchClass == null) {
                return null;
            }

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<UpdateResult> saveMatch(ClientMatchData<?> matchData) {
        return replace(Filters.eq("_id", matchData.getId().toString()), matchData, true);
    }

    public Mono<Document> deleteMatch(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
