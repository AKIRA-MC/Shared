package fr.rhodless.shared.profile;

import com.google.gson.annotations.SerializedName;
import fr.rhodless.shared.profile.settings.ClientProfileSettings;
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

    private ClientProfileSettings settings;

    private long lastSeen;

    private long firstSeen;

    private long playTime;

    private int coins;

    private int hosts;

    public ClientProfile(UUID uniqueId, String name) {
        this.uniqueId = uniqueId;
        this.name = name;
    }
}
