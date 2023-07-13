package fr.rhodless.shared.profile;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.profile.protocol.ProfileUpdatePacket;
import fr.rhodless.shared.profile.load.ProfileResult;
import lombok.Getter;

import java.util.*;


@Getter
public class ClientProfileHandler implements ProfileHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Profile> onlineProfiles = new HashMap<>();

    private final IMap<UUID, ClientProfile> playersCache;
    private final IMap<String, UUID> nameToUUIDCache;
    private final IMap<UUID, String> uuidToNameCache;

    public ClientProfileHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.playersCache = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.PROFILES_MAP);
        this.nameToUUIDCache = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.NAME_TO_UUID_MAP);
        this.uuidToNameCache = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.UUID_TO_NAME_MAP);
    }

    @Override
    public Collection<Profile> getOnlineProfiles() {
        return onlineProfiles.values();
    }

    public Map<UUID, Profile> getOnlineProfilesMap() {
        return this.onlineProfiles;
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

        this.playersCache.setAsync(uniqueId, newProfile);
        this.nameToUUIDCache.setAsync(name.toLowerCase(), uniqueId);
        this.uuidToNameCache.setAsync(uniqueId, name);

        this.clientAPI.getMongoHandler().getProfileCollection().saveProfile(newProfile).subscribe();

        if (online) {
            this.onlineProfiles.put(uniqueId, newProfile);
        }

        return newProfile;
    }

    @Override
    public void saveProfile(Profile profile) {
        ClientProfile clientProfile = (ClientProfile) profile;
        this.playersCache.setAsync(profile.getUniqueId(), clientProfile);
        this.clientAPI.getMongoHandler().getProfileCollection().saveProfile(clientProfile).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new ProfileUpdatePacket(clientProfile));
    }

    @Override
    public ProfileResult loadProfile(String name) {
        ProfileResult profileResult = new ProfileResult();

        // once the uuid is loaded, get the profile
        this.nameToUUIDCache.getAsync(name.toLowerCase()).thenAccept(uniqueId -> {
            if (this.onlineProfiles.containsKey(uniqueId)) {
                profileResult.getSuccess().accept(this.onlineProfiles.get(uniqueId));
                return;
            }

            if (uniqueId != null) {
                this.loadProfileResult(profileResult, uniqueId);
            } else {
                profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            }
        }).exceptionally(throwable -> {
            profileResult.getFailure().accept(new NullPointerException("Profile not found"));
            return null;
        });

        return profileResult;
    }

    @Override
    public Map<UUID, String> getUsernames(Set<UUID> uuids) {
        return this.uuidToNameCache.getAll(uuids);
    }

    @Override
    public boolean hasProfile(UUID uniqueId) {
        return this.uuidToNameCache.containsKey(uniqueId);
    }

    @Override
    public boolean hasProfile(String name) {
        return this.nameToUUIDCache.containsKey(name.toLowerCase());
    }

    @Override
    public ProfileResult loadProfile(UUID uniqueId) {
        ProfileResult profileResult = new ProfileResult();

        if (this.onlineProfiles.containsKey(uniqueId)) {
            profileResult.getSuccess().accept(this.onlineProfiles.get(uniqueId));
            return profileResult;
        }

        this.loadProfileResult(profileResult, uniqueId);

        return profileResult;
    }

    public ClientProfile loadProfileSync(UUID uniqueId) {
        if (this.onlineProfiles.containsKey(uniqueId)) {
            return (ClientProfile) this.onlineProfiles.get(uniqueId);
        }

        if (this.playersCache.containsKey(uniqueId)) {
            return this.playersCache.get(uniqueId);
        } else {
            return this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).block();
        }
    }

    private void loadProfileResult(ProfileResult profileResult, UUID uniqueId) {
        System.out.println("Starting to load profile " + uniqueId);
        long start = System.currentTimeMillis();
        if (this.playersCache.containsKey(uniqueId)) {
            this.playersCache.getAsync(uniqueId).thenAccept(profile -> {
                if (profile != null) {
                    profileResult.getSuccess().accept(profile);

                    System.out.println("Loaded profile " + uniqueId + " in " + (System.currentTimeMillis() - start) + "ms");
                } else {
                    profileResult.getFailure().accept(new NullPointerException("Profile not found"));
                }
            });
        } else {
            this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).subscribe(clientProfile -> {
                if (clientProfile != null) {
                    this.playersCache.setAsync(uniqueId, clientProfile);
                    profileResult.getSuccess().accept(clientProfile);

                    playersCache.putAsync(uniqueId, clientProfile);
                    System.out.println("Loaded profile " + uniqueId + " in " + (System.currentTimeMillis() - start) + "ms");
                } else {
                    profileResult.getFailure().accept(new NullPointerException("Profile not found"));
                }
            });
        }
    }
}
