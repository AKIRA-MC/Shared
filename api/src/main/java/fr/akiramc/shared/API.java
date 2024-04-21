package fr.akiramc.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import fr.akiramc.shared.antivpn.AntiVPNHandler;
import fr.akiramc.shared.guild.GuildHandler;
import fr.akiramc.shared.history.HistoryHandler;
import fr.akiramc.shared.i18n.Translatable;
import fr.akiramc.shared.i18n.TranslatableLang;
import fr.akiramc.shared.i18n.TranslationHandler;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.ProfileHandler;
import fr.akiramc.shared.profile.modules.twofactor.TwoFactorHandler;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.punishment.PunishmentHandler;
import fr.akiramc.shared.rank.RankHandler;
import fr.akiramc.shared.report.ReportHandler;
import fr.akiramc.shared.server.ServerHandler;
import fr.akiramc.shared.server.bukkit.queue.QueueHandler;
import fr.akiramc.shared.statistics.StatisticsHandler;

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

    public static ListeningScheduledExecutorService getExecutorService() {
        return implementation.getExecutorService();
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

    public static HistoryHandler getHistoryHandler() {
        return implementation.getHistoryHandler();
    }

    public static AntiVPNHandler getAntiVPNHandler() {
        return implementation.getAntiVPNHandler();
    }

    public static PunishmentHandler getPunishmentHandler() {
        return implementation.getPunishmentHandler();
    }

    public static StatisticsHandler getStatisticsHandler() {
        return implementation.getStatisticsHandler();
    }

    public static QueueHandler getQueueHandler() {
        return implementation.getQueueHandler();
    }

    public static TwoFactorHandler getTwoFactorHandler() {
        return implementation.getTwoFactorHandler();
    }

    public static ReportHandler getReportHandler() {
        return implementation.getReportHandler();
    }

    public static <T extends Translatable> T translation(Class<T> clazz, TranslatableLang lang) {
        return implementation.getTranslationHandler().translation(clazz, lang);
    }

    public static <T extends Translatable> T translation(Class<T> clazz, Profile profile) {
        return implementation.getTranslationHandler().translation(clazz, profile);
    }

    public static TranslationHandler getTranslationHandler() {
        return implementation.getTranslationHandler();
    }

    public interface Implementation {
        Logger getLogger();

        ListeningScheduledExecutorService getExecutorService();

        ProfileHandler getProfileHandler();

        ProtocolHandler getProtocolHandler();

        RankHandler getRankHandler();

        ServerHandler getServerHandler();

        GuildHandler getGuildHandler();

        HistoryHandler getHistoryHandler();

        AntiVPNHandler getAntiVPNHandler();

        PunishmentHandler getPunishmentHandler();

        StatisticsHandler getStatisticsHandler();

        QueueHandler getQueueHandler();

        TwoFactorHandler getTwoFactorHandler();

        ReportHandler getReportHandler();

        TranslationHandler getTranslationHandler();
    }
}
