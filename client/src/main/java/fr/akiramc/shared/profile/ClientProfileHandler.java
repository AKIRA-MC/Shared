package fr.akiramc.shared.profile;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.profile.modules.alts.protocol.listener.AltListener;
import fr.akiramc.shared.profile.modules.alts.protocol.packet.ProfileAltAddPacket;
import fr.akiramc.shared.profile.modules.alts.protocol.packet.ProfileAltRemovePacket;
import fr.akiramc.shared.profile.practice.WrapperProfileData;
import fr.akiramc.shared.profile.practice.collection.NameColorCollection;
import fr.akiramc.shared.profile.practice.collection.ProfileDataCollection;
import fr.akiramc.shared.profile.protocol.ProfileUpdatePacket;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.util.chat.SharedColor;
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
    private final IMap<String, String> nameToTextureCache;

    private final Map<String, ClientProfile> disguiseFakeProfiles = new HashMap<>();
    private final Map<UUID, ClientProfile> disguiseFakeProfilesUniqueId = new HashMap<>();
    private final Map<UUID, UUID> disguiseToRealProfile = new HashMap<>();

    // Practice, only usefull for the rest api for now
    private final IMap<UUID, WrapperProfileData> profileDataMap;
    private final IMap<UUID, SharedColor> profileColors;

    private final ProfileDataCollection profileDataCollection;
    private final NameColorCollection nameColorCollection;

    public ClientProfileHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        HazelcastHandler hazelcastHandler = clientAPI.getHazelcastHandler();
        this.playersCache = hazelcastHandler.getMap(HazelcastHandler.PROFILES_MAP);
        this.nameToUUIDCache = hazelcastHandler.getMap(HazelcastHandler.NAME_TO_UUID_MAP);
        this.uuidToNameCache = hazelcastHandler.getMap(HazelcastHandler.UUID_TO_NAME_MAP);
        this.discordToUUIDCache = hazelcastHandler.getMap(HazelcastHandler.DISCORD_TO_UUID_MAP);
        this.discordCodeToUUIDCache = hazelcastHandler.getMap(HazelcastHandler.DISCORD_CACHE_TO_UUID_MAP);
        this.nameToTextureCache = hazelcastHandler.getMap(HazelcastHandler.UUID_TO_TEXTURE_MAP);

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();

        AltListener altListener = new AltListener(clientAPI);
        protocolHandler.registerAdapter(ProfileAltAddPacket.class, altListener);
        protocolHandler.registerAdapter(ProfileAltRemovePacket.class, altListener);

        // Practice
        this.profileDataMap = hazelcastHandler.getMap(HazelcastHandler.PRACTICE_PROFILES);
        this.profileColors = hazelcastHandler.getMap(HazelcastHandler.PROFILE_COLORS_MAP);

        this.profileDataCollection = new ProfileDataCollection(clientAPI.getMongoHandler());
        this.nameColorCollection = new NameColorCollection(clientAPI.getMongoHandler());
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
        if (disguiseFakeProfiles.containsKey(name.toLowerCase())) {
            return disguiseFakeProfiles.get(name.toLowerCase());
        }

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
    public void loadProfileTexture(String name, Consumer<String> consumer) {
        if (disguiseFakeProfiles.containsKey(name.toLowerCase())) {
            consumer.accept(disguiseFakeProfiles.get(name.toLowerCase()).getTextureValue());
            return;
        }

        nameToTextureCache.getAsync(name.toLowerCase()).thenAccept(consumer);
    }

    @Override
    public String getProfileTexture(String name) {
        String lowerCaseName = name.toLowerCase();
        if (disguiseFakeProfiles.containsKey(lowerCaseName)) {
            return disguiseFakeProfiles.get(lowerCaseName).getTextureValue();
        }

        return nameToTextureCache.get(lowerCaseName);
    }

    @Override
    public Profile createProfile(UUID uniqueId, String name, boolean online, String ip) {
        ClientProfile newProfile = new ClientProfile(uniqueId, name);

        long timeMillis = System.currentTimeMillis();

        newProfile.setFirstSeen(timeMillis);
        newProfile.setPlayTime(0);
        newProfile.setLastSeen(timeMillis);
        newProfile.setLastLogin(timeMillis);
        newProfile.setNewIp(ip);

        this.playersCache.putAsync(uniqueId, newProfile);
        this.nameToUUIDCache.putAsync(name.toLowerCase(), uniqueId);
        this.uuidToNameCache.putAsync(uniqueId, name);

        if (online) {
            this.onlineProfiles.put(uniqueId, newProfile);
        }
        clientAPI.getMongoHandler().getProfileCollection().saveProfile(newProfile).subscribe();

        return newProfile;
    }

    @Override
    public void saveProfile(Profile profile) {
        if (profile.isDisguiseProfile()) {
            return;
        }

        ClientProfile clientProfile = (ClientProfile) profile;
        this.playersCache.putAsync(profile.getUniqueId(), clientProfile);

        if (!clientAPI.getServerHandler().isPlayerOnline(profile.getUniqueId())) {
            clientAPI.getMongoHandler().getProfileCollection().saveProfile(clientProfile).subscribe();
        }

        clientAPI.getProtocolHandler().sendPacket(new ProfileUpdatePacket(clientProfile));
    }

    @Override
    public void forceSaveProfile(Profile profile) {
        if (profile.isDisguiseProfile()) {
            return;
        }

        ClientProfile clientProfile = (ClientProfile) profile;
        this.playersCache.putAsync(profile.getUniqueId(), clientProfile);

        clientAPI.getMongoHandler().getProfileCollection().saveProfile(clientProfile).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new ProfileUpdatePacket(clientProfile));
    }

    @Override
    public void loadProfile(String name, Consumer<Profile> consumer) {
        if (disguiseFakeProfiles.containsKey(name.toLowerCase())) {
            consumer.accept(disguiseFakeProfiles.get(name.toLowerCase()));
            return;
        }

        for (Map.Entry<UUID, Profile> entry : onlineProfiles.entrySet()) {
            Profile profile = entry.getValue();

            if (profile.getName().equalsIgnoreCase(name)) {
                consumer.accept(profile);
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

        if (disguiseFakeProfilesUniqueId.containsKey(uuid)) {
            return disguiseFakeProfilesUniqueId.get(uuid).getName();
        }

        if (this.onlineProfiles.containsKey(uuid)) {
            return this.onlineProfiles.get(uuid).getName();
        }

        return this.uuidToNameCache.get(uuid);
    }

    @Override
    public UUID getUniqueId(String name) {
        String lowerCaseName = name.toLowerCase();
        if (disguiseFakeProfiles.containsKey(lowerCaseName)) {
            return disguiseFakeProfiles.get(lowerCaseName).getUniqueId();
        }

        return this.nameToUUIDCache.get(lowerCaseName);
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
        if (disguiseFakeProfilesUniqueId.containsKey(uniqueId)) {
            consumer.accept(disguiseFakeProfilesUniqueId.get(uniqueId));
            return;
        }

        if (this.onlineProfiles.containsKey(uniqueId)) {
            consumer.accept(this.onlineProfiles.get(uniqueId));
            return;
        }

        this.loadProfileResult(consumer, uniqueId);
    }

    @Override
    public ClientProfile loadProfile(UUID uniqueId) {
        if (disguiseFakeProfilesUniqueId.containsKey(uniqueId)) {
            return disguiseFakeProfilesUniqueId.get(uniqueId);
        }

        if (this.onlineProfiles.containsKey(uniqueId)) {
            return (ClientProfile) this.onlineProfiles.get(uniqueId);
        }

        if (this.playersCache.containsKey(uniqueId)) {
            try {
                ClientProfile profile = this.playersCache.get(uniqueId);

                if (profile != null) {
                    return profile;
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.playersCache.remove(uniqueId);
            }
        }

        return this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).block();
    }

    @Override
    public Profile loadProfile(String name) {
        if (disguiseFakeProfiles.containsKey(name.toLowerCase())) {
            return disguiseFakeProfiles.get(name.toLowerCase());
        }

        UUID uniqueId = this.nameToUUIDCache.get(name.toLowerCase());
        if (uniqueId != null) {
            return this.loadProfile(uniqueId);
        }

        return null;
    }

    private void loadProfileResult(Consumer<Profile> consumer, UUID uniqueId) {
        if (this.playersCache.containsKey(uniqueId)) {
            try {
                this.playersCache.getAsync(uniqueId).thenAccept(consumer);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                this.playersCache.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private void loadFromMongo(Consumer<Profile> consumer, UUID uniqueId) {
        this.clientAPI.getMongoHandler().getProfileCollection().loadProfile(uniqueId).subscribe(clientProfile -> {
            if (clientProfile != null) {
                this.playersCache.putAsync(uniqueId, clientProfile);
                consumer.accept(clientProfile);
            } else {
                consumer.accept(null);
            }
        });
    }


    // Practice stuff
    @Override
    public SharedColor getColor(UUID uniqueId) {
        return this.profileColors.getOrDefault(uniqueId, SharedColor.GRAY);
    }

    @Override
    public void setColor(UUID uniqueId, SharedColor color) {
        this.profileColors.putAsync(uniqueId, color);
        nameColorCollection.saveNameColor(uniqueId, color).subscribe();
    }

    public WrapperProfileData loadProfileData(UUID uniqueId) {
        if (profileDataMap.containsKey(uniqueId)) {
            return profileDataMap.get(uniqueId);
        }

        return profileDataCollection.loadProfileData(uniqueId).block();
    }

    public void loadProfileData(UUID uniqueId, Consumer<WrapperProfileData> callback) {
        if (profileDataMap.containsKey(uniqueId)) {
            return;
        }

        profileDataCollection.loadProfileData(uniqueId).subscribe(callback);
    }
}
