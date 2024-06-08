package fr.akiramc.shared.guild;

import fr.akiramc.shared.API;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * This class is used to manage the guilds. It is mainly used to load, save, and delete guilds.
 *
 * @see API#getGuildHandler()
 */
public interface GuildHandler {
    /**
     * Returns the guilds that are currently loaded in the Java cache
     * A cached guild means that there is most likely a member of the guild online
     *
     * @return The loaded guilds
     */
    Collection<Guild> getLoadedGuilds();

    /**
     * Retrieves a guild from the cache by its unique id
     * The returned value may be null if the guild is not loaded
     *
     * @param id The unique id of the guild
     * @return The guild
     * @see #getLoadedGuilds()
     * @see #loadGuild(UUID, Consumer)
     */
    Guild getGuild(UUID id);

    /**
     * Retrieves a guild from the cache by the unique id of a player
     * The returned value may be null if the player is not in a guild or the guild is not loaded
     *
     * @param player The unique id of the player
     * @return The guild of the player
     */
    Guild getGuildFromPlayer(UUID player);

    /**
     * Loads a guild from the database by its unique id
     * The consumer will be called when the guild is loaded
     * The consumer will be called on the main thread whilst the guild is loaded on a separate thread
     * The time response may vary depending on specific cases such as if the guild is loaded
     * in the java cache or in the nearby cache
     *
     * @param id       The unique id of the guild
     * @param consumer The consumer that will be called when the guild is loaded
     */
    void loadGuild(UUID id, Consumer<Guild> consumer);

    /**
     * Loads a guild from the database by its unique id
     * The method will block the current thread until the guild is loaded
     * The time response may vary depending on specific cases such as if the guild is loaded
     * in the java cache or in the nearby cache
     *
     * @param id The unique id of the guild
     * @return The guild
     * @see #loadGuild(UUID, Consumer)
     */
    Guild loadGuildSync(UUID id);

    /**
     * Loads a guild from the database by the unique id of a player
     * The consumer will be called when the guild is loaded
     * The consumer will be called on the main thread whilst the guild is loaded on a separate thread
     * The time response may vary depending on specific cases such as if the guild is loaded
     * in the java cache or in the nearby cache
     * <p>
     * The returned value may be null if the player is not in a guild
     *
     * @param player   The unique id of the player
     * @param consumer The consumer that will be called when the guild is loaded
     */
    void loadGuildFromPlayer(UUID player, Consumer<Guild> consumer);

    /**
     * Saves the guild persistently in the database
     * The guild will be saved asynchronously on a separate thread
     * If the guild already exists in the database, it will be updated
     *
     * @param guild The guild to save
     */
    void saveGuild(Guild guild);

    /**
     * Creates a guild persistently in the database
     * The guild will be saved asynchronously on a separate thread
     *
     * @param guild The guild to create
     */
    void createGuild(Guild guild);

    /**
     * Returns whether a guild with the name exists
     * The method will block the current thread until the guild is loaded but since
     * it loads the information from the nearby cache, the response time should be very low
     *
     * @param name The name of the guild
     * @return Whether a guild with the name exists
     */
    boolean exists(String name);

    /**
     * Deletes a guild from the database
     * The guild will be deleted asynchronously on a separate thread
     *
     * @param guild The guild to delete
     */
    void deleteGuild(Guild guild);
}
