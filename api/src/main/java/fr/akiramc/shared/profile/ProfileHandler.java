package fr.akiramc.shared.profile;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

public interface ProfileHandler {
    Collection<Profile> getOnlineProfiles();

    Profile getProfile(UUID uniqueId);

    Profile getProfile(String name);

    Profile loadProfileFromDiscordId(String discordId);

    void saveProfile(Profile profile);

    void loadProfile(UUID uniqueId, Consumer<Profile> consumer);

    void loadProfileTexture(String name, Consumer<String> consumer);

    String getProfileTexture(String name);

    Profile createProfile(UUID uniqueId, String name, boolean online, String ip);

    boolean hasProfile(UUID uniqueId);

    boolean hasProfile(String name);

    Map<UUID, String> getUsernames(Set<UUID> uuids);

    String getUsername(UUID uuid);

    UUID getUniqueId(String name);

    void forceSaveProfile(Profile profile);

    void loadProfile(String name, Consumer<Profile> consumer);

    Profile loadProfile(UUID uniqueId);

    Profile loadProfile(String name);
}