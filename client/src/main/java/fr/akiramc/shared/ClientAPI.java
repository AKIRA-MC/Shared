package fr.akiramc.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import fr.akiramc.shared.achievement.ClientAchievementHandler;
import fr.akiramc.shared.cup.CupHandler;
import fr.akiramc.shared.event.ClientEventHandler;
import fr.akiramc.shared.ip.ClientIPHandler;
import fr.akiramc.shared.polar.PolarHandler;
import fr.akiramc.shared.guild.ClientGuildHandler;
import fr.akiramc.shared.guild.protocol.delete.GuildDeleteListener;
import fr.akiramc.shared.guild.protocol.delete.GuildDeletePacket;
import fr.akiramc.shared.guild.protocol.update.GuildUpdateListener;
import fr.akiramc.shared.guild.protocol.update.GuildUpdatePacket;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.i18n.ClientTranslationHandler;
import fr.akiramc.shared.i18n.TranslationHandler;
import fr.akiramc.shared.match.ClientMatchHandler;
import fr.akiramc.shared.mode.ClientModeHandler;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.ClientProfileHandler;
import fr.akiramc.shared.profile.protocol.ProfileUpdateListener;
import fr.akiramc.shared.profile.protocol.ProfileUpdatePacket;
import fr.akiramc.shared.protocol.ClientProtocolHandler;
import fr.akiramc.shared.protocol.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.impl.FriendListMenuPacket;
import fr.akiramc.shared.protocol.impl.GrantListMenuPacket;
import fr.akiramc.shared.protocol.impl.GuildMenuPacket;
import fr.akiramc.shared.protocol.impl.IgnoreListMenuPacket;
import fr.akiramc.shared.protocol.impl.link.ProfileLinkPacket;
import fr.akiramc.shared.protocol.impl.staff.StaffBroadcastPacket;
import fr.akiramc.shared.punishment.ClientPunishmentHandler;
import fr.akiramc.shared.rank.ClientRankHandler;
import fr.akiramc.shared.report.ClientReportHandler;
import fr.akiramc.shared.screenshare.ClientScreenShareHandler;
import fr.akiramc.shared.server.ClientServerHandler;
import fr.akiramc.shared.server.bukkit.queue.ClientQueueHandler;
import fr.akiramc.shared.server.protocol.entityid.EntityIdChangeListener;
import fr.akiramc.shared.server.protocol.entityid.EntityIdChangePacket;
import fr.akiramc.shared.server.protocol.network.NetworkUpdateListener;
import fr.akiramc.shared.server.protocol.network.NetworkUpdatePacket;
import fr.akiramc.shared.server.protocol.queue.*;
import fr.akiramc.shared.server.protocol.send.SendPlayerPacket;
import fr.akiramc.shared.statistics.ClientStatisticsHandler;
import fr.akiramc.shared.tickets.ClientTicketHandler;
import fr.akiramc.shared.twofactor.ClientTwoFactorHandler;
import fr.akiramc.shared.util.IPUtil;
import fr.akiramc.shared.util.concurrent.CombinedExecutor;
import lombok.Getter;

import java.util.logging.Logger;

@Getter
public class ClientAPI implements API.Implementation {
    @Getter
    private static ClientAPI instance;

    public static final boolean DEV;
    public static final boolean BETA;

    private final Logger logger;

    private final MongoHandler mongoHandler;
    private final HazelcastHandler hazelcastHandler;

    private final ClientProfileHandler profileHandler;
    private final ClientProtocolHandler protocolHandler;
    private final ClientRankHandler rankHandler;
    private final ClientServerHandler serverHandler;
    private final ClientGuildHandler guildHandler;
    private final ClientMatchHandler matchHandler;
    private final ClientPunishmentHandler punishmentHandler;
    private final ClientStatisticsHandler statisticsHandler;
    private final ClientQueueHandler queueHandler;
    private final ClientTwoFactorHandler twoFactorHandler;
    private final ClientReportHandler reportHandler;
    private final PolarHandler polarHandler;
    private final CupHandler cupHandler;

    private final ListeningScheduledExecutorService executorService;
    private final ClientTranslationHandler translationHandler;
    private final ClientModeHandler modeHandler;
    private final ClientAchievementHandler achievementHandler;
    private final ClientScreenShareHandler screenShareHandler;
    private final ClientEventHandler eventHandler;
    private final ClientIPHandler ipHandler;
    private final ClientTicketHandler ticketHandler;

    private final String ip;
    private final int port;

    public ClientAPI(String ip, int port, Logger logger) {
        instance = this;

        this.ip = ip;
        this.port = port;

        this.logger = logger;
        this.executorService = MoreExecutors.listeningDecorator(new CombinedExecutor(this, "Shared-Client"));

        this.translationHandler = new ClientTranslationHandler(this);
        this.mongoHandler = new MongoHandler(this);
        this.hazelcastHandler = new HazelcastHandler(ip, this);
        this.protocolHandler = new ClientProtocolHandler(ip, this);
        this.eventHandler = new ClientEventHandler(this);

        this.profileHandler = new ClientProfileHandler(this);
        this.rankHandler = new ClientRankHandler(this);
        this.serverHandler = new ClientServerHandler(ip, port, this);
        this.guildHandler = new ClientGuildHandler(this);
        this.matchHandler = new ClientMatchHandler(this);
        this.punishmentHandler = new ClientPunishmentHandler(this);
        this.statisticsHandler = new ClientStatisticsHandler(this);
        this.queueHandler = new ClientQueueHandler(this);
        this.twoFactorHandler = new ClientTwoFactorHandler(this);
        this.reportHandler = new ClientReportHandler(this);
        this.polarHandler = new PolarHandler(this);
        this.cupHandler = new CupHandler(this);
        this.modeHandler = new ClientModeHandler(this);
        this.achievementHandler = new ClientAchievementHandler();
        this.screenShareHandler = new ClientScreenShareHandler(this);
        this.ipHandler = new ClientIPHandler(this);
        this.ticketHandler = new ClientTicketHandler(this);

        this.registerPackets();
    }

    public ClientAPI(int port, Logger logger) {
        this(IPUtil.getPublicIpAddress(), port, logger);
    }

    private void registerPackets() {
        protocolHandler.registerAdapter(ProfileUpdatePacket.class, new ProfileUpdateListener(profileHandler));
        protocolHandler.registerAdapter(NetworkUpdatePacket.class, new NetworkUpdateListener(serverHandler));
        protocolHandler.registerAdapter(EntityIdChangePacket.class, new EntityIdChangeListener(serverHandler));
        protocolHandler.registerAdapter(GuildUpdatePacket.class, new GuildUpdateListener(guildHandler));
        protocolHandler.registerAdapter(GuildDeletePacket.class, new GuildDeleteListener(guildHandler));

        protocolHandler.registerAdapter(SendPlayerPacket.class, null);
        protocolHandler.registerAdapter(FriendListMenuPacket.class, null);
        protocolHandler.registerAdapter(GrantListMenuPacket.class, null);
        protocolHandler.registerAdapter(IgnoreListMenuPacket.class, null);
        protocolHandler.registerAdapter(GuildMenuPacket.class, null);
        protocolHandler.registerAdapter(AddPlayerGameQueuePacket.class, null);
        protocolHandler.registerAdapter(AddPlayerHostQueuePacket.class, null);
        protocolHandler.registerAdapter(QueueUpdatePacket.class, null);
        protocolHandler.registerAdapter(CreateQueuePacket.class, null);
        protocolHandler.registerAdapter(RemovePlayerQueuePacket.class, null);
        protocolHandler.registerAdapter(DiscordMessagePacket.class, null);
        protocolHandler.registerAdapter(StaffBroadcastPacket.class, null);
        protocolHandler.registerAdapter(ProfileLinkPacket.class, null);
    }

    static {
        String devMode = System.getProperty("fr.akiramc.shared.dev");
        if (devMode == null) {
            System.out.println("Dev mode not specified, defaulting to false");
            DEV = false;
        } else {
            try {
                System.out.println("Dev mode specified, setting to " + devMode);
                DEV = Boolean.parseBoolean(devMode);
            } catch (Exception e) {
                throw new RuntimeException("Invalid dev mode value: " + devMode);
            }
        }

        String betaMode = System.getProperty("fr.akiramc.shared.beta");
        if (betaMode == null) {
            System.out.println("Beta mode not specified, defaulting to false");
            BETA = false;
        } else {
            try {
                System.out.println("Beta mode specified, setting to " + betaMode);
                BETA = Boolean.parseBoolean(betaMode);
            } catch (Exception e) {
                throw new RuntimeException("Invalid beta mode value: " + betaMode);
            }
        }
    }
}
