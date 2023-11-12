package fr.akiramc.shared.profile;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.profile.protocol.ProfileUpdatePacket;
import lombok.Getter;

import java.util.*;
import java.util.function.Consumer;


@Getter
public class ClientProfileHandler implements ProfileHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Profile> onlineProfiles = new HashMap<>();

    private final IMap<UUID, ClientProfile> playersCache;
    private final IMap<String, UUID> nameToUUIDCache;
    private final IMap<UUID, String> uuidToNameCache;

    // Discord
    private final IMap<String, UUID> discordToUUIDCache;
    private final IMap<Integer, UUID> discordCodeToUUIDCache;

    public ClientProfileHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        HazelcastInstance hazelcastInstance = clientAPI.getHazelcastHandler().getHzcInstance();
        this.playersCache = hazelcastInstance.getMap(HazelcastHandler.PROFILES_MAP);
        this.nameToUUIDCache = hazelcastInstance.getMap(HazelcastHandler.NAME_TO_UUID_MAP);
        this.uuidToNameCache = hazelcastInstance.getMap(HazelcastHandler.UUID_TO_NAME_MAP);
        this.discordToUUIDCache = hazelcastInstance.getMap(HazelcastHandler.DISCORD_TO_UUID_MAP);
        this.discordCodeToUUIDCache = hazelcastInstance.getMap(HazelcastHandler.DISCORD_CACHE_TO_UUID_MAP);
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

    public boolean hasCode(UUID uuid) {
        return this.discordCodeToUUIDCache.containsValue(uuid);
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
    public Profile loadProfileFromDiscordId(String discordId) {
        if (!discordToUUIDCache.containsKey(discordId)) {
            return null;
        }

        UUID uuid = discordToUUIDCache.get(discordId);

        return loadProfile(uuid);
    }

    @Override
    public Profile createProfile(UUID uniqueId, String name, boolean online, String ip) {
        ClientProfile newProfile = new ClientProfile(uniqueId, name);
        newProfile.setFirstSeen(System.currentTimeMillis());
        newProfile.setPlayTime(0);
        newProfile.setLastSeen(System.currentTimeMillis());
        newProfile.setNewIp(ip);

        this.playersCache.putAsync(uniqueId, newProfile);
        this.nameToUUIDCache.putAsync(name.toLowerCase(), uniqueId);
        this.uuidToNameCache.putAsync(uniqueId, name);

        if (online) {
            this.onlineProfiles.put(uniqueId, newProfile);
        }

        return newProfile;
    }

    @Override
    public void saveProfile(Profile profile) {
        ClientProfile clientProfile = (ClientProfile) profile;
        long ms = System.currentTimeMillis();
        this.playersCache.putAsync(profile.getUniqueId(), clientProfile).thenAccept(aVoid ->
                System.out.println("Saved profile " + clientProfile.getName() + " to HazelCast in " + (System.currentTimeMillis() - ms) + "ms"));

        if (!clientAPI.getServerHandler().isPlayerOnline(profile.getUniqueId())) {
            clientAPI.getMongoHandler().getProfileCollection().saveProfile(clientProfile).subscribe();
        }

        clientAPI.getProtocolHandler().sendPacket(new ProfileUpdatePacket(clientProfile));
    }

    @Override
    public void loadProfile(String name, Consumer<Profile> consumer) {
        long startTime = System.currentTimeMillis();
        for (Map.Entry<UUID, Profile> entry : onlineProfiles.entrySet()) {
            Profile profile = entry.getValue();

            if (profile.getName().equalsIgnoreCase(name)) {
                consumer.accept(profile);
                System.out.println("Loaded profile " + name + " in " + (System.currentTimeMillis() - startTime) + "ms (by Cache)");
                return;
            }
        }

        // once the uuid is loaded, get the profile
        this.nameToUUIDCache.getAsync(name.toLowerCase()).thenAccept(uniqueId -> {
            if (this.onlineProfiles.containsKey(uniqueId)) {
                consumer.accept(this.onlineProfiles.get(uniqueId));
                return;
            }

            if (uniqueId != null) {
                this.loadProfileResult(consumer, uniqueId);
            } else {
                consumer.accept(null);
            }
        }).exceptionally(throwable -> {
            consumer.accept(null);
            return null;
        });
    }

    @Override
    public Map<UUID, String> getUsernames(Set<UUID> uuids) {
        return this.uuidToNameCache.getAll(uuids);
    }

    @Override
    public String getUsername(UUID uuid) {
        if (uuid.equals(new UUID(0, 0))) {
            return "Console";
        }

        if (this.onlineProfiles.containsKey(uuid)) {
            return this.onlineProfiles.get(uuid).getName();
        }

        return this.uuidToNameCache.get(uuid);
    }

    @Override
    public UUID getUniqueId(String name) {
        return this.nameToUUIDCache.get(name.toLowerCase());
    }

    @Override
    public boolean hasProfile(UUID uniqueId) {
        this.loadProfile(uniqueId);

        return this.uuidToNameCache.containsKey(uniqueId);
    }

    @Override
    public boolean hasProfile(String name) {
        return this.nameToUUIDCache.containsKey(name.toLowerCase());
    }

    @Override
    public void loadProfile(UUID uniqueId, Consumer<Profile> consumer) {
        if (this.onlineProfiles.containsKey(uniqueId)) {
            consumer.accept(this.onlineProfiles.get(uniqueId));
            return;
        }

        this.loadProfileResult(consumer, uniqueId);
    }

    @Override
    public ClientProfile loadProfile(UUID uniqueId) {
        long startTime = System.currentTimeMillis();
        if (this.onlineProfiles.containsKey(uniqueId)) {
            return (ClientProfile) this.onlineProfiles.get(uniqueId);
        }

        if (this.playersCache.containsKey(uniqueId)) {
            try {
                ClientProfile profile = this.playersCache.get(uniqueId);

                if (profile != null) {
                    System.out.println("Loaded profile " + profile.getName() + " in " + (System.currentTimeMillis() - startTime) + "ms (by HazelCast)");
                    return profile;
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Failed to load profile from HazelCast, removing it and loading from MongoDB");
                this.playersCache.remove(uniqueId);
            }
        }

        ClientProfile clientProfile =  this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).block();
        System.out.println("Loaded profile " + (clientProfile == null ? "Unknown" : clientProfile.getName()) + " in " + (System.currentTimeMillis() - startTime) + "ms (by Mongo)");
        return clientProfile;
    }

    @Override
    public Profile loadProfile(String name) {
        UUID uniqueId = this.nameToUUIDCache.get(name.toLowerCase());
        if (uniqueId != null) {
            return this.loadProfile(uniqueId);
        }

        return null;
    }

    private void loadProfileResult(Consumer<Profile> consumer, UUID uniqueId) {
        long startTime = System.currentTimeMillis();
        if (this.playersCache.containsKey(uniqueId)) {
            try {
                this.playersCache.getAsync(uniqueId).thenAccept(clientProfile -> {
                    consumer.accept(clientProfile);
                    System.out.println("Loaded profile " + clientProfile.getName() + " in " + (System.currentTimeMillis() - startTime) + "ms (by HazelCast)");
                });
                return;
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Failed to load profile from HazelCast, removing it and loading from MongoDB");
                this.playersCache.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private void loadFromMongo(Consumer<Profile> consumer, UUID uniqueId) {
        long startTime = System.currentTimeMillis();

        this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).subscribe(clientProfile -> {
            if (clientProfile != null) {
                this.playersCache.putAsync(uniqueId, clientProfile);
                consumer.accept(clientProfile);
                System.out.println("Loaded profile " + clientProfile.getName() + " in " + (System.currentTimeMillis() - startTime) + "ms (by Mongo)");

                playersCache.putAsync(uniqueId, clientProfile);
            } else {
                consumer.accept(null);
            }
        });
    }
}
