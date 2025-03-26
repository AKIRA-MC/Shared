package fr.akiramc.shared.mongo;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.WriteConcern;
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
    private final MatchCollection matchCollection;
    private final PunishmentsCollection punishmentsCollection;
    private final StatisticCollection statisticCollection;
    private final ErrataProfileCollection errataProfileCollection;
    private final ModeCollection modeCollection;

    public MongoHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        try {
            String mongoIps = System.getenv("MONGO_IPS");
            String akiraKey = System.getenv("AKIRA_KEY");

            client = MongoClients.create(MongoClientSettings.builder()
                    .codecRegistry(CODEC_REGISTRY)
                    .applicationName("Infrastructure")
                    .applyConnectionString(new ConnectionString(
                            "mongodb://" + akiraKey + '@' + mongoIps +
                                    "&w=1&journal=true&retryWrites=false" // Paramètres critiques
                    ))
                    .writeConcern(new WriteConcern(1))
                    .applyToSocketSettings(builder ->
                            builder.connectTimeout(2, TimeUnit.SECONDS))
                    .applyToConnectionPoolSettings(builder ->
                            builder.maxSize(50).minSize(5))
                    .build());

        } catch (Exception e) {
            clientAPI.getLogger().log(Level.SEVERE, "Couldn't connect to MongoDB.");
            throw e;
        }

        this.database = client.getDatabase(ClientAPI.DEV ? "infrastructure_dev" : ClientAPI.BETA ? "infrastructure_beta" : "infrastructure");
        clientAPI.getLogger().info("Connected to MongoDB with db " + this.database.getName());

        this.profileCollection = new ProfileCollection(this);
        this.rankCollection = new RankCollection(this);
        this.guildCollection = new GuildCollection(this);
        this.matchCollection = new MatchCollection(this);
        this.punishmentsCollection = new PunishmentsCollection(this);
        this.statisticCollection = new StatisticCollection(this);
        this.errataProfileCollection = new ErrataProfileCollection(this);
        this.modeCollection = new ModeCollection(this);
    }
}
