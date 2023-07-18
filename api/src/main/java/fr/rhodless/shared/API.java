package fr.rhodless.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import fr.rhodless.shared.antivpn.AntiVPNHandler;
import fr.rhodless.shared.guild.GuildHandler;
import fr.rhodless.shared.profile.ProfileHandler;
import fr.rhodless.shared.protocol.ProtocolHandler;
import fr.rhodless.shared.rank.Rank;
import fr.rhodless.shared.rank.RankHandler;
import fr.rhodless.shared.server.ServerHandler;

import java.util.logging.Logger;

public class API {
    private static Implementation implementation;

    public static void setImplementation(Implementation implementation) {
        if (API.implementation != null) {
            throw new UnsupportedOperationException("API already initialized");
        }

        API.implementation = implementation;
    }

    public static Logger getLogger() {
        return implementation.getLogger();
    }

    public static ProfileHandler getProfileHandler() {
        return implementation.getProfileHandler();
    }

    public static ProtocolHandler getProtocolHandler() {
        return implementation.getProtocolHandler();
    }

    public static RankHandler getRankHandler() {
        return implementation.getRankHandler();
    }

    public static ServerHandler getServerHandler() {
        return implementation.getServerHandler();
    }

    public static GuildHandler getGuildHandler() {
        return implementation.getGuildHandler();
    }

    public static ListeningScheduledExecutorService getExecutorService() {
        return implementation.getExecutorService();
    }

    public static AntiVPNHandler getAntiVPNHandler() {
        return implementation.getAntiVPNHandler();
    }

    public interface Implementation {
        Logger getLogger();

        ProfileHandler getProfileHandler();

        ProtocolHandler getProtocolHandler();

        RankHandler getRankHandler();

        ServerHandler getServerHandler();

        GuildHandler getGuildHandler();

        ListeningScheduledExecutorService getExecutorService();

        AntiVPNHandler getAntiVPNHandler();
    }
}
