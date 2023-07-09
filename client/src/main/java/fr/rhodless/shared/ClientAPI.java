package fr.rhodless.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.messaging.listeners.ProfileUpdateListener;
import fr.rhodless.shared.messaging.packets.ProfileUpdatePacket;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.protocol.ClientProtocolHandler;
import fr.rhodless.shared.rank.ClientRankHandler;
import fr.rhodless.shared.util.concurrent.CombinedExecutor;
import lombok.Getter;

import java.util.logging.Logger;

@Getter
public class ClientAPI implements API.Implementation {
    @Getter
    private static ClientAPI instance;

    private final Logger logger;

    private final MongoHandler mongoHandler;
    private final HazelcastHandler hazelcastHandler;

    private final ClientProfileHandler profileHandler;
    private final ClientProtocolHandler protocolHandler;
    private final ClientRankHandler rankHandler;

    private final ListeningScheduledExecutorService executorService;

    public ClientAPI(Logger logger) {
        instance = this;

        this.logger = logger;

        this.mongoHandler = new MongoHandler(this);
        this.hazelcastHandler = new HazelcastHandler(this);

        this.profileHandler = new ClientProfileHandler(this);
        this.protocolHandler = new ClientProtocolHandler(this);
        this.rankHandler = new ClientRankHandler(this);

        this.executorService = MoreExecutors.listeningDecorator(new CombinedExecutor("Shared-Client"));

        this.registerPackets();
    }

    private void registerPackets() {
        // Profile update
        protocolHandler.registerPacket(ProfileUpdatePacket.class);
        protocolHandler.registerListener(new ProfileUpdateListener());
    }
}
