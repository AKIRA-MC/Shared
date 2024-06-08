package fr.akiramc.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import fr.akiramc.shared.connection.ConnectionHandler;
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

/**
 * This class is used to get the different handlers of the API.
 */
public class API {
    private static Implementation implementation;

    /**
     * Defines the implementation to use for the API, this method can only be called once
     * and must be called before any other method
     *
     * @param implementation The implementation to use
     * @throws UnsupportedOperationException If the implementation is already set
     */
    public static void setImplementation(Implementation implementation) {
        if (API.implementation != null) {
            throw new UnsupportedOperationException("API already initialized");
        }

        API.implementation = implementation;
    }

    /**
     * Gets the main logger for the API
     *
     * @return The logger
     */
    public static Logger getLogger() {
        return implementation.getLogger();
    }

    /**
     * Gets the executor service used by the API
     * The executor service is a scheduled executor service that can be used to schedule tasks
     * and run them asynchronously. It uses a combined thread pool to run tasks in parallel
     * <p>
     * The executor service is mainly used for database operations and other tasks that
     * should not be run on the main thread for performance reasons
     *
     * @return The executor service used by the API
     */
    public static ListeningScheduledExecutorService getExecutorService() {
        return implementation.getExecutorService();
    }

    /**
     * Gets the profile handler used by the API
     * The profile handler is used to manage player profiles and their data
     *
     * @return The profile handler
     */
    public static ProfileHandler getProfileHandler() {
        return implementation.getProfileHandler();
    }

    /**
     * Gets the protocol handler used by the API
     * The protocol handler is used to manage the communication between the API and the server
     * <p>
     * The purpose of the protocol handler is to handle incoming and outgoing messages
     * and to manage the connection between the API and the server
     *
     * @return The protocol handler
     */
    public static ProtocolHandler getProtocolHandler() {
        return implementation.getProtocolHandler();
    }

    /**
     * Gets the rank handler used by the API
     * The rank handler is used to manage player ranks and permissions
     *
     * @return The rank handler
     */
    public static RankHandler getRankHandler() {
        return implementation.getRankHandler();
    }

    /**
     * Gets the server handler used by the API
     * The server handler is used to manage server data and settings
     * <p>
     * The purpose of the server handler is to manage the list of servers, their settings
     * and to handle server specific operations
     *
     * @return The server handler
     */
    public static ServerHandler getServerHandler() {
        return implementation.getServerHandler();
    }

    /**
     * Gets the guild handler used by the API
     * The guild handler is used to manage guild data and settings
     * <p>
     * The purpose of the guild handler is to manage the list of guilds, their settings
     * and to handle guild specific operations
     *
     * @return The guild handler
     */
    public static GuildHandler getGuildHandler() {
        return implementation.getGuildHandler();
    }

    /**
     * Gets the history handler used by the API
     * The history handler is used to manage player history data
     * <p>
     * The history data is used to store the player's match history
     *
     * @return The history handler
     */
    public static HistoryHandler getHistoryHandler() {
        return implementation.getHistoryHandler();
    }

    /**
     * Gets the connection handler used by the API
     * The connection handler is used to manage player connections and IP addresses
     * <p>
     * The main purpose of the connection handler is to check if a player is using a VPN
     *
     * @return The connection handler
     */
    public static ConnectionHandler getConnectionHandler() {
        return implementation.getConnectionHandler();
    }

    /**
     * Gets the punishment handler used by the API
     * The punishment handler is used to manage player punishments
     * <p>
     * The purpose of the punishment handler is to manage player bans, mutes, kicks and other punishments
     * and to handle punishment related operations
     *
     * @return The punishment handler
     */
    public static PunishmentHandler getPunishmentHandler() {
        return implementation.getPunishmentHandler();
    }

    /**
     * Gets the statistics handler used by the API
     * The statistics handler is used to manage player statistics
     * <p>
     * The purpose of the statistics handler is to manage player statistics and to handle statistics related operations
     * such as fetching player statistics, updating statistics and calculating statistics
     *
     * @return The statistics handler
     */
    public static StatisticsHandler getStatisticsHandler() {
        return implementation.getStatisticsHandler();
    }

    /**
     * Gets the queue handler used by the API
     * The queue handler is used to manage player queues and queue data
     * <p>
     * The main purpose of the queue handler is to handle the queue system to join games
     * taking into account the player's rank, join time and other factors
     *
     * @return The queue handler
     */
    public static QueueHandler getQueueHandler() {
        return implementation.getQueueHandler();
    }

    /**
     * Gets the two factor handler used by the API
     * The two factor handler is used to manage two factor authentication for player accounts
     * <p>
     * The two factor authentication is used to secure player accounts and to prevent unauthorized access
     * It is mainly used for staff members and players with high permissions
     *
     * @return The two factor handler
     */
    public static TwoFactorHandler getTwoFactorHandler() {
        return implementation.getTwoFactorHandler();
    }

    /**
     * Gets the report handler used by the API
     * The report handler is used to manage player reports and report data
     * <p>
     * The purpose of the report handler is to store player reports in the time
     * for them to be reviewed by staff members
     *
     * @return The report handler
     */
    public static ReportHandler getReportHandler() {
        return implementation.getReportHandler();
    }

    /**
     * Gets the translation handler used by the API
     * The translation handler is used to manage translations for the API
     * <p>
     * The purpose of the translation handler is to internationalize the API
     * and to provide translations for different languages following the
     * player's language settings
     *
     * @return The translation handler
     */
    public static TranslationHandler getTranslationHandler() {
        return implementation.getTranslationHandler();
    }

    /**
     * Translates a class to a specific language
     * The translation is done using the translation handler
     * and the class
     * <p>
     * The main goal of the translation method is to provide translations
     * for classes to simplify the translation process
     *
     * @param clazz The class to translate
     * @param lang  The language to translate to
     * @param <T>   The type of the class
     * @return The translated class
     */
    public static <T extends Translatable> T translation(Class<T> clazz, TranslatableLang lang) {
        return implementation.getTranslationHandler().translation(clazz, lang);
    }

    /**
     * Returns a similar value to the translation method using a {@link TranslatableLang} object
     * but using a {@link Profile} object instead to gather the player's language settings
     *
     * @param clazz   The class to translate
     * @param profile The profile to translate to
     * @param <T>     The type of the class
     * @return The translated class
     * @see #translation(Class, TranslatableLang)
     */
    public static <T extends Translatable> T translation(Class<T> clazz, Profile profile) {
        return implementation.getTranslationHandler().translation(clazz, profile);
    }

    /**
     * This interface is used to get the different handlers of the API
     */
    public interface Implementation {
        /**
         * @return The main logger for the API
         * @see API#getLogger()
         */
        Logger getLogger();

        /**
         * @return The executor service used by the API
         * @see API#getExecutorService()
         */
        ListeningScheduledExecutorService getExecutorService();

        /**
         * @return The profile handler used by the API
         * @see API#getProfileHandler()
         */
        ProfileHandler getProfileHandler();

        /**
         * @return The protocol handler used by the API
         * @see API#getProtocolHandler()
         */
        ProtocolHandler getProtocolHandler();

        /**
         * @return The rank handler used by the API
         * @see API#getRankHandler()
         */
        RankHandler getRankHandler();

        /**
         * @return The server handler used by the API
         * @see API#getServerHandler()
         */
        ServerHandler getServerHandler();

        /**
         * @return The guild handler used by the API
         * @see API#getGuildHandler()
         */
        GuildHandler getGuildHandler();

        /**
         * @return The history handler used by the API
         * @see API#getHistoryHandler()
         */
        HistoryHandler getHistoryHandler();

        /**
         * @return The connection handler used by the API
         * @see API#getConnectionHandler()
         */
        ConnectionHandler getConnectionHandler();

        /**
         * @return The punishment handler used by the API
         * @see API#getPunishmentHandler()
         */
        PunishmentHandler getPunishmentHandler();

        /**
         * @return The statistics handler used by the API
         * @see API#getStatisticsHandler()
         */
        StatisticsHandler getStatisticsHandler();

        /**
         * @return The queue handler used by the API
         * @see API#getQueueHandler()
         */
        QueueHandler getQueueHandler();

        /**
         * @return The two factor handler used by the API
         * @see API#getTwoFactorHandler()
         */
        TwoFactorHandler getTwoFactorHandler();

        /**
         * @return The report handler used by the API
         * @see API#getReportHandler()
         */
        ReportHandler getReportHandler();

        /**
         * @return The translation handler used by the API
         * @see API#getTranslationHandler()
         */
        TranslationHandler getTranslationHandler();
    }
}
