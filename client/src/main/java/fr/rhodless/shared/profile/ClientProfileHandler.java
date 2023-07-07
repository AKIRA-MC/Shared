package fr.rhodless.shared.profile;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.profile.load.ProfileResult;
import lombok.Getter;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Getter
public class ClientProfileHandler implements ProfileHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Profile> onlineProfiles = new HashMap<>();
    private final IMap<UUID, ClientProfile> playersCache;
    private final IMap<String, UUID> nameToUUIDCache;

    public ClientProfileHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.playersCache = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.PROFILES_MAP);
        this.nameToUUIDCache = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.NAME_TO_UUID_MAP);
    }

    @Override
    public Collection<Profile> getOnlineProfiles() {
        return onlineProfiles.values();
    }

    public Map<UUID, Profile> getCacheProfiles() {
        return onlineProfiles;
    }

    public Profile getProfile(UUID uuid) {
        return this.onlineProfiles.get(uuid);
    }

    @Override
    public Profile getProfile(String name) {
        for (Profile value : onlineProfiles.values()) {
            if (value.getName().equalsIgnoreCase(name)) {
                return value;
            }
        }

        return null;
    }

    @Override
    public Profile createProfile(UUID uniqueId, String name, boolean online) {
        ClientProfile newProfile = new ClientProfile(uniqueId, name);

        playersCache.setAsync(uniqueId, newProfile);
        nameToUUIDCache.setAsync(name.toLowerCase(), uniqueId);
        clientAPI.getMongoHandler().getProfileCollection().saveProfile(newProfile).subscribe();

        onlineProfiles.put(uniqueId, newProfile);

        if (online) {
            this.onlineProfiles.put(uniqueId, newProfile);
        }

        return newProfile;
    }

    @Override
    public void saveProfile(Profile profile) {
        playersCache.setAsync(profile.getUniqueId(), (ClientProfile) profile);
        clientAPI.getMongoHandler().getProfileCollection().saveProfile((ClientProfile) profile).subscribe();
    }

    @Override
    public ProfileResult loadProfile(String name) {
        ProfileResult profileResult = new ProfileResult();

        // once the uuid is loaded, get the profile
        nameToUUIDCache.getAsync(name.toLowerCase()).thenAccept(uuid -> {
            if (uuid != null) {
                playersCache.getAsync(uuid).thenAccept(profile -> {
                    if (profile != null) {
                        profileResult.getSuccess().accept(profile);
                    } else {
                        profileResult.getFailure().accept(new NullPointerException("Profile not found"));
                    }
                });
            } else {
                profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            }
        });

        return profileResult;
    }

    @Override
    public boolean hasProfile(UUID uniqueId) {
        return playersCache.containsKey(uniqueId);
    }

    @Override
    public boolean hasProfile(String name) {
        return nameToUUIDCache.containsKey(name.toLowerCase());
    }

    @Override
    public ProfileResult loadProfile(UUID uniqueId) {
        ProfileResult profileResult = new ProfileResult();

        playersCache.getAsync(uniqueId).thenAccept(profile -> {
            if (profile != null) {
                profileResult.getSuccess().accept(profile);
            } else {
                profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            }
        });

        return profileResult;
    }
}
