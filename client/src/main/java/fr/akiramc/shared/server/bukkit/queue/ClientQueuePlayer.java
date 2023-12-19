package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import lombok.Getter;

import java.util.UUID;

@Getter
public class ClientQueuePlayer implements QueuePlayer {

    private final UUID uniqueId;
    private final String name;
    private final long inserted;
    private final int priority;

    public ClientQueuePlayer(UUID uniqueId) {
        Profile profile = API.getProfileHandler().getProfile(uniqueId);

        this.uniqueId = uniqueId;
        this.name = profile.getName();
        this.inserted = System.currentTimeMillis();
        this.priority = profile.getRanks().getActiveGrant().getRank().getWeight();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientQueuePlayer that = (ClientQueuePlayer) o;

        return uniqueId.equals(that.uniqueId);
    }

    @Override
    public int hashCode() {
        return uniqueId.hashCode();
    }
}
