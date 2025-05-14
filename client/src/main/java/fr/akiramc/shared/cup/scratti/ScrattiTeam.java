package fr.akiramc.shared.cup.scratti;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class ScrattiTeam {
    @SerializedName("_id")
    private final UUID uniqueId = UUID.randomUUID();
    private final String name;
    private final UUID owner;
    private final List<UUID> members = new ArrayList<>();
    private final List<UUID> invited = new ArrayList<>();
    private final String threadId;

    private int kills = 0;
    private int matches = 0;
    private int wins = 0;
    private long playTime = 0;
    private int points = 0;

    public ScrattiTeam(String name, UUID owner, String threadId) {
        this.name = name;
        this.owner = owner;
        this.threadId = threadId;
    }

    public boolean isOwner(UUID uuid) {
        return owner.equals(uuid);
    }

    public boolean isMember(UUID uuid) {
        return members.contains(uuid);
    }
}
