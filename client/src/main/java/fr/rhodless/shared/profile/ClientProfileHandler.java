package fr.rhodless.shared.profile;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.profile.load.CustomResult;
import fr.rhodless.shared.profile.load.ProfileResult;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientProfileHandler implements ProfileHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Profile> profiles = new HashMap<>();

    public ClientProfileHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
    }

    @Override
    public Collection<Profile> getProfiles() {
        return profiles.values();
    }

    public Map<UUID, Profile> getCacheProfiles() {
        return profiles;
    }

    public Profile getProfile(UUID uuid) {
        return this.profiles.get(uuid);
    }

    @Override
    public Profile getProfile(String name) {
        for (Profile value : profiles.values()) {
            if (value.getName().equalsIgnoreCase(name)) {
                return value;
            }
        }

        return null;
    }

    @Override
    public void saveProfile(Profile profile) {
        clientAPI.getMongoHandler().getProfileCollection().saveProfile((ClientProfile) profile).subscribe();
    }

    @Override
    public ProfileResult loadProfile(String name) {
        ProfileResult profileResult = new ProfileResult();

        clientAPI.getMongoHandler().getProfileCollection().loadProfileByName(name).subscribe(profile -> {
            if (profile != null) {
                profileResult.getSuccess().accept(profile);
            } else {
                profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            }
        });

        return profileResult;
    }

    @Override
    public CustomResult<Boolean> hasProfile(UUID uniqueId) {
        CustomResult<Boolean> result = new CustomResult<>();

        clientAPI.getMongoHandler().getProfileCollection().hasProfile(uniqueId).subscribe(exists -> result.getSuccess().accept(exists));

        return result;
    }

    @Override
    public ProfileResult loadProfile(UUID uniqueId) {
        ProfileResult profileResult = new ProfileResult();

        clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).subscribe(profile -> {
            if (profile != null) {
                profileResult.getSuccess().accept(profile);
            } else {
                profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            }

        });

        return profileResult;
    }
}
