package fr.akiramc.shared.profile;

import fr.akiramc.shared.API;
import fr.akiramc.shared.util.chat.SharedColor;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * This interface is used to manage the profiles of the players.
 *
 * @see API#getProfileHandler()
 */
public interface ProfileHandler {
    /**
     * This method will return all the online profiles
     *
     * @return The online profiles
     */
    Collection<Profile> getOnlineProfiles();

    /**
     * This method only works if the player is currently online and connected to this instance
     * otherwise it will return null, use {@link #loadProfile(UUID)} to load a profile
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    Profile getProfile(UUID uniqueId);

    /**
     * This method only works if the player is currently online and connected to this instance
     * otherwise it will return null, use {@link #loadProfile(String)} or {@link #getUniqueId(String)} with {@link #loadProfile(UUID)}
     * to load a profile
     *
     * @param name The name of the player
     * @return The profile of the player
     */
    Profile getProfile(String name);

    /**
     * This method loads a profile from the discord id
     * if the player is not found it will return null
     *
     * @param discordId The discord id of the player
     * @return The profile of the player
     */
    Profile loadProfileFromDiscordId(String discordId);

    /**
     * This method will save asynchronously the profile persistently
     *
     * @param profile The profile to save
     */
    void saveProfile(Profile profile);

    /**
     * This method loads a profile asynchronously from the unique id
     * if the player is not found the consumer will be called with null
     *
     * @param uniqueId The unique id of the player
     * @param consumer The consumer to accept the profile
     */
    void loadProfile(UUID uniqueId, Consumer<Profile> consumer);

    /**
     * This methods loads asynchronously a profile texture value from the name of the player
     * if the player is not found the consumer will be called with null
     *
     * @param name     The name of the player
     * @param consumer The consumer to accept the profile texture
     */
    void loadProfileTexture(String name, Consumer<String> consumer);

    /**
     * This methods loads synchronously a profile texture value from the name of the player
     * if the player is not found the consumer will be called with null. This method is blocking
     * the main thread while it waits for the response
     *
     * @param name The name of the player
     * @return The profile texture of the player
     */
    String getProfileTexture(String name);

    /**
     * This method creates a profile instance with the given parameters
     *
     * @param uniqueId The unique id of the player
     * @param name     The name of the player
     * @param online   If the player is online
     * @param ip       The non-hashed ip of the player
     * @return The created profile
     */
    Profile createProfile(UUID uniqueId, String name, boolean online, String ip);

    /**
     * This method will return if the player has a profile
     * it will not load the profile
     *
     * @param uniqueId The unique id of the player
     * @return If the player has a profile
     */
    boolean hasProfile(UUID uniqueId);

    /**
     * This method will return if the player has a profile from its name
     * it will not load the profile
     *
     * @param name The name of the player
     * @return If the player has a profile
     */
    boolean hasProfile(String name);

    /**
     * This method is faster than the {@link #getUsername(UUID)} method since it will get all the usernames at once
     * it will return a map with the uuids as keys and the usernames as values
     *
     * @param uuids The uuids to get the usernames from
     * @return The usernames of the uuids
     */
    Map<UUID, String> getUsernames(Set<UUID> uuids);

    /**
     * This synchronous method will return the username of the uuid
     * it will block the main thread while it waits for the response
     * Since the usernames are stored in a nearby cache it should be fast
     * and shouldn't impact gameplay
     *
     * @param uuid The uuid to get the username from
     * @return The username of the uuid
     */
    String getUsername(UUID uuid);

    /**
     * This method will return the unique id of the player from its name
     * it will block the main thread while it waits for the response
     * Since the usernames are stored in a nearby cache it should be fast
     * and shouldn't impact gameplay
     *
     * @param name The name of the player
     * @return The unique id of the player
     */
    UUID getUniqueId(String name);

    /**
     * This method forces the profile to save asynchronously in the database,
     * it will not check if the profile is still online. In opposite to {@link #saveProfile(Profile)}
     * that only saves the profile in the database if the player is not online
     *
     * @param profile The profile to force save
     */
    void forceSaveProfile(Profile profile);

    /**
     * This method will load a profile from the name of the player
     * if the player is not found the consumer will be called with null
     * It is recommended to use the {@link #loadProfile(UUID)} method if you have the unique id
     * Or get the unique id with {@link #getUniqueId(String)} and then use the {@link #loadProfile(UUID)} method
     *
     * @param name     The name of the player
     * @param consumer The consumer to accept the profile
     */
    void loadProfile(String name, Consumer<Profile> consumer);

    /**
     * This method will load asynchronously a profile from the unique id
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    Profile loadProfile(UUID uniqueId);

    /**
     * This method will load synchronously a profile from the name of the player
     * it will block the main thread while it waits for the response
     *
     * @param name The name of the player
     * @return The profile of the player
     */
    Profile loadProfile(String name);

    // Practice stuff
    SharedColor getColor(UUID uniqueId);

    void setColor(UUID uniqueId, SharedColor color);
}