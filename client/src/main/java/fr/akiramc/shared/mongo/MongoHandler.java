package fr.akiramc.shared.mongo;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import com.mongodb.reactivestreams.client.MongoDatabase;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.collections.*;
import lombok.Getter;
import org.bson.codecs.LongCodec;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

@Getter
public class MongoHandler {
    protected static final CodecRegistry CODEC_REGISTRY = CodecRegistries.fromRegistries(
            MongoClientSettings.getDefaultCodecRegistry(),
            CodecRegistries.fromCodecs(new LongCodec()));

    private final ClientAPI clientAPI;

    private final MongoClient client;
    private final MongoDatabase database;

    private final ProfileCollection profileCollection;
    private final RankCollection rankCollection;
    private final GuildCollection guildCollection;
    private final HistoryCollection historyCollection;
    private final WhitelistedAddressesCollection whitelistedIPsCollection;
    private final WhitelistedPlayersCollection whitelistedPlayersCollection;
    private final PunishmentsCollection punishmentsCollection;
    private final StatisticCollection statisticCollection;
    private final IpInfoCollection ipInfoCollection;

    public MongoHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        try {
            client = MongoClients.create(MongoClientSettings.builder()
                    .codecRegistry(CODEC_REGISTRY)
                    .applicationName("Infrastructure")
                    .applyConnectionString(new ConnectionString("mongodb://localhost:27017"))
                    .retryWrites(true)
                    .applyToConnectionPoolSettings(builder -> builder.maxConnectionIdleTime(5, TimeUnit.SECONDS))
                    .build());
        } catch (Exception e) {
            clientAPI.getLogger().log(Level.SEVERE, "Couldn't connect to MongoDB.");
            throw e;
        }
        this.database = client.getDatabase(ClientAPI.DEV ? "infrastructure_dev" : "infrastructure");
        clientAPI.getLogger().info("Connected to MongoDB with db " + this.database.getName());

        this.profileCollection = new ProfileCollection(this);
        this.rankCollection = new RankCollection(this);
        this.guildCollection = new GuildCollection(this);
        this.historyCollection = new HistoryCollection(this);
        this.whitelistedIPsCollection = new WhitelistedAddressesCollection(this);
        this.ipInfoCollection = new IpInfoCollection(this);
        this.whitelistedPlayersCollection = new WhitelistedPlayersCollection(this);
        this.punishmentsCollection = new PunishmentsCollection(this);
        this.statisticCollection = new StatisticCollection(this);
    }
}
