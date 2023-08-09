package fr.rhodless.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import fr.rhodless.shared.antivpn.ClientAntiVPNHandler;
import fr.rhodless.shared.guild.ClientGuildHandler;
import fr.rhodless.shared.guild.protocol.delete.GuildDeleteListener;
import fr.rhodless.shared.guild.protocol.delete.GuildDeletePacket;
import fr.rhodless.shared.guild.protocol.update.GuildUpdateListener;
import fr.rhodless.shared.guild.protocol.update.GuildUpdatePacket;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.profile.protocol.ProfileUpdateListener;
import fr.rhodless.shared.profile.protocol.ProfileUpdatePacket;
import fr.rhodless.shared.protocol.ClientProtocolHandler;
import fr.rhodless.shared.protocol.impl.FriendListMenuPacket;
import fr.rhodless.shared.protocol.impl.GuildMenuPacket;
import fr.rhodless.shared.protocol.impl.IgnoreListMenuPacket;
import fr.rhodless.shared.punishment.ClientPunishmentHandler;
import fr.rhodless.shared.rank.ClientRankHandler;
import fr.rhodless.shared.server.ClientServerHandler;
import fr.rhodless.shared.server.bukkit.queue.ClientQueueHandler;
import fr.rhodless.shared.server.bukkit.queue.QueueHandler;
import fr.rhodless.shared.server.protocol.network.NetworkUpdateListener;
import fr.rhodless.shared.server.protocol.network.NetworkUpdatePacket;
import fr.rhodless.shared.server.protocol.queue.AddPlayerGameQueuePacket;
import fr.rhodless.shared.server.protocol.queue.AddPlayerUHCQueuePacket;
import fr.rhodless.shared.server.protocol.queue.QueueCreatePacket;
import fr.rhodless.shared.server.protocol.queue.QueueUpdatePacket;
import fr.rhodless.shared.server.protocol.send.SendPlayerPacket;
import fr.rhodless.shared.server.protocol.update.ServerDeleteListener;
import fr.rhodless.shared.server.protocol.update.ServerDeletePacket;
import fr.rhodless.shared.server.protocol.update.ServerUpdateListener;
import fr.rhodless.shared.server.protocol.update.ServerUpdatePacket;
import fr.rhodless.shared.statistics.ClientStatisticsHandler;
import fr.rhodless.shared.statistics.defaults.list.ClientJJKStatisticData;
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
    private final ClientServerHandler serverHandler;
    private final ClientGuildHandler guildHandler;
    private final ClientAntiVPNHandler antiVPNHandler;
    private final ClientPunishmentHandler punishmentHandler;
    private final ClientStatisticsHandler statisticsHandler;
    private final ClientQueueHandler queueHandler;

    private final ListeningScheduledExecutorService executorService;

    public ClientAPI(Logger logger) {
        instance = this;

        new ClientJJKStatisticData();

        this.logger = logger;
        this.executorService = MoreExecutors.listeningDecorator(new CombinedExecutor("Shared-Client"));

        this.mongoHandler = new MongoHandler(this);
        this.hazelcastHandler = new HazelcastHandler(this);

        this.profileHandler = new ClientProfileHandler(this);
        this.protocolHandler = new ClientProtocolHandler(this);
        this.rankHandler = new ClientRankHandler(this);
        this.serverHandler = new ClientServerHandler(this);
        this.guildHandler = new ClientGuildHandler(this);
        this.antiVPNHandler = new ClientAntiVPNHandler(this);
        this.punishmentHandler = new ClientPunishmentHandler(this);
        this.statisticsHandler = new ClientStatisticsHandler(this);
        this.queueHandler = new ClientQueueHandler(this);

        this.registerPackets();
    }

    private void registerPackets() {
        // Profile update
        protocolHandler.registerAdapter(ProfileUpdatePacket.class, new ProfileUpdateListener(profileHandler));
        protocolHandler.registerAdapter(ServerUpdatePacket.class, new ServerUpdateListener(serverHandler));
        protocolHandler.registerAdapter(ServerDeletePacket.class, new ServerDeleteListener(serverHandler));
        protocolHandler.registerAdapter(NetworkUpdatePacket.class, new NetworkUpdateListener(serverHandler));
        protocolHandler.registerAdapter(GuildUpdatePacket.class, new GuildUpdateListener(guildHandler));
        protocolHandler.registerAdapter(GuildDeletePacket.class, new GuildDeleteListener(guildHandler));

        protocolHandler.registerAdapter(SendPlayerPacket.class, null);
        protocolHandler.registerAdapter(FriendListMenuPacket.class, null);
        protocolHandler.registerAdapter(IgnoreListMenuPacket.class, null);
        protocolHandler.registerAdapter(GuildMenuPacket.class, null);
        protocolHandler.registerAdapter(AddPlayerGameQueuePacket.class, null);
        protocolHandler.registerAdapter(AddPlayerUHCQueuePacket.class, null);
        protocolHandler.registerAdapter(QueueUpdatePacket.class, null);
        protocolHandler.registerAdapter(QueueCreatePacket.class, null);
    }
}
