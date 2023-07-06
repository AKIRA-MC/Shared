package fr.rhodless.shared.profile;

import fr.rhodless.shared.profile.load.CustomResult;
import fr.rhodless.shared.profile.load.ProfileResult;

import java.util.Collection;
import java.util.UUID;

public interface ProfileHandler {
    Collection<Profile> getProfiles();

    Profile getProfile(UUID uniqueId);

    Profile getProfile(String name);

    void saveProfile(Profile profile);

    ProfileResult loadProfile(UUID uniqueId);

    CustomResult<Boolean> hasProfile(UUID uniqueId);

    ProfileResult loadProfile(String name);
}