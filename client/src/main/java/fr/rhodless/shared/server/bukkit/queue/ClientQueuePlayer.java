package fr.rhodless.shared.server.bukkit.queue;

import fr.rhodless.shared.API;
import fr.rhodless.shared.profile.Profile;
import lombok.Getter;

import java.util.UUID;

@Getter
public class ClientQueuePlayer implements QueuePlayer {

    private final UUID uuid;
    private final String name;
    private final long inserted;
    private final int priority;

    public ClientQueuePlayer(UUID uuid) {
        Profile profile = API.getProfileHandler().getProfile(uuid);

        this.uuid = uuid;
        this.name = profile.getName();
        this.inserted = System.currentTimeMillis();
        this.priority = profile.getRanks().getActiveGrant().getRank().getWeight();
    }
}
