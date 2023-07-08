package fr.rhodless.shared.profile;

import com.google.gson.annotations.SerializedName;
import fr.rhodless.shared.profile.modules.ranks.ClientProfileRanks;
import fr.rhodless.shared.profile.modules.settings.ClientProfileSettings;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfile implements Profile {
    @SerializedName("_id")
    private UUID uniqueId;

    private String name;

    private ClientProfileSettings settings = new ClientProfileSettings();

    private ClientProfileRanks ranks = new ClientProfileRanks();

    private long lastSeen = -1L;

    private long firstSeen = -1L;

    private long playTime = -1L;

    private int coins = 2000;

    private int hosts = 0;

    public ClientProfile(UUID uniqueId, String name) {
        this.uniqueId = uniqueId;
        this.name = name;
    }
}
