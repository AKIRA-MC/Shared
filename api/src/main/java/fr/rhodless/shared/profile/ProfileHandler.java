package fr.rhodless.shared.profile;

import fr.rhodless.shared.profile.load.CustomResult;
import fr.rhodless.shared.profile.load.ProfileResult;

import java.util.Collection;
import java.util.UUID;

public interface ProfileHandler {
    Collection<Profile> getOnlineProfiles();

    Profile getProfile(UUID uniqueId);

    Profile getProfile(String name);

    void saveProfile(Profile profile);

    ProfileResult loadProfile(UUID uniqueId);

    Profile createProfile(UUID uniqueId, String name, boolean online);

    boolean hasProfile(UUID uniqueId);

    boolean hasProfile(String name);

    ProfileResult loadProfile(String name);
}