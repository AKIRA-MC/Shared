package fr.akiramc.shared.server.bukkit.impl.uhc;

import com.google.gson.annotations.Expose;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientUHCBlacklist implements UHCBlacklist {

    @Expose
    private UUID uniqueId;

    @Expose
    private String reason;

    @Expose
    private long executedAt;
}
