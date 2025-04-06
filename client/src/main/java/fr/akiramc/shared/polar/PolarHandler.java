package fr.akiramc.shared.polar;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

public class PolarHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, PolarProfile> playersCache;

    public PolarHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        HazelcastHandler hazelcastHandler = clientAPI.getHazelcastHandler();
        this.playersCache = hazelcastHandler.getMap(HazelcastHandler.POLAR_PROFILES);
    }

    public PolarProfile createProfile(UUID uniqueId) {
        PolarProfile newProfile = new PolarProfile(uniqueId);
        this.playersCache.putAsync(uniqueId, newProfile);
        clientAPI.getMongoHandler().getPolarProfileCollection().saveProfile(newProfile).subscribe();

        return newProfile;
    }

    public void saveProfile(PolarProfile profile) {
        this.playersCache.putAsync(profile.getUniqueId(), profile);

        clientAPI.getMongoHandler().getPolarProfileCollection().saveProfile(profile).subscribe();
    }

    public boolean hasProfile(UUID uniqueId) {
        return Objects.equals(clientAPI.getMongoHandler().getPolarProfileCollection().hasProfile(uniqueId).block(), true);
    }

    public void loadProfile(UUID uniqueId, Consumer<PolarProfile> consumer) {
        this.loadProfileResult(consumer, uniqueId);
    }

    public PolarProfile loadProfile(UUID uniqueId) {
        if (this.playersCache.containsKey(uniqueId)) {
            try {
                PolarProfile profile = this.playersCache.get(uniqueId);

                if (profile != null) {
                    return profile;
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.playersCache.remove(uniqueId);
            }
        }

        return this.clientAPI.getMongoHandler().getPolarProfileCollection().loadProfile(uniqueId).block();
    }

    private void loadProfileResult(Consumer<PolarProfile> consumer, UUID uniqueId) {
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

    private void loadFromMongo(Consumer<PolarProfile> consumer, UUID uniqueId) {
        this.clientAPI.getMongoHandler().getPolarProfileCollection().loadProfile(uniqueId).subscribe(clientProfile -> {
            if (clientProfile != null) {
                this.playersCache.putAsync(uniqueId, clientProfile);
                consumer.accept(clientProfile);
            } else {
                consumer.accept(null);
            }
        });
    }
}
