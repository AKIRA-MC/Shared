package fr.rhodless.shared;

import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.messaging.listeners.ProfileUpdateListener;
import fr.rhodless.shared.messaging.packets.ProfileUpdatePacket;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.rabbitmq.ClientProtocolHandler;
import lombok.Getter;

import java.util.logging.Logger;

@Getter
public class ClientAPI implements API.Implementation {
    @Getter
    private static ClientAPI instance;

    private final Logger logger;

    private final MongoHandler mongoHandler;
    private final ClientProfileHandler profileHandler;
    private final HazelcastHandler hazelcastHandler;
    private final ClientProtocolHandler protocolHandler;

    public ClientAPI(Logger logger) {
        instance = this;

        this.logger = logger;

        this.mongoHandler = new MongoHandler(this);
        this.profileHandler = new ClientProfileHandler(this);
        this.hazelcastHandler = new HazelcastHandler(this);
        this.protocolHandler = new ClientProtocolHandler(this);

        this.registerPackets();
    }

    private void registerPackets() {
        protocolHandler.registerPacket(ProfileUpdatePacket.class);
        protocolHandler.registerListener(new ProfileUpdateListener());
    }
}
