package fr.akiramc.shared.errata;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

public class ErrataHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, ErrataProfile> playersCache;

    public ErrataHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        HazelcastHandler hazelcastHandler = clientAPI.getHazelcastHandler();
        this.playersCache = hazelcastHandler.getMap(HazelcastHandler.ERRATA_PROFILES);
    }

    public ErrataProfile createProfile(UUID uniqueId) {
        ErrataProfile newProfile = new ErrataProfile(uniqueId);
        this.playersCache.putAsync(uniqueId, newProfile);
        clientAPI.getMongoHandler().getErrataProfileCollection().saveProfile(newProfile).subscribe();

        return newProfile;
    }

    public void saveProfile(ErrataProfile profile) {
        this.playersCache.putAsync(profile.getUniqueId(), profile);

        clientAPI.getMongoHandler().getErrataProfileCollection().saveProfile(profile).subscribe();
    }

    public boolean hasProfile(UUID uniqueId) {
        return Objects.equals(clientAPI.getMongoHandler().getErrataProfileCollection().hasProfile(uniqueId).block(), true);
    }

    public void loadProfile(UUID uniqueId, Consumer<ErrataProfile> consumer) {
        this.loadProfileResult(consumer, uniqueId);
    }

    public ErrataProfile loadProfile(UUID uniqueId) {
        if (this.playersCache.containsKey(uniqueId)) {
            try {
                ErrataProfile profile = this.playersCache.get(uniqueId);

                if (profile != null) {
                    return profile;
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.playersCache.remove(uniqueId);
            }
        }

        return this.clientAPI.getMongoHandler().getErrataProfileCollection().loadProfile(uniqueId).block();
    }

    private void loadProfileResult(Consumer<ErrataProfile> consumer, UUID uniqueId) {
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

    private void loadFromMongo(Consumer<ErrataProfile> consumer, UUID uniqueId) {
        this.clientAPI.getMongoHandler().getErrataProfileCollection().loadProfile(uniqueId).subscribe(clientProfile -> {
            if (clientProfile != null) {
                this.playersCache.putAsync(uniqueId, clientProfile);
                consumer.accept(clientProfile);
            } else {
                consumer.accept(null);
            }
        });
    }
}
