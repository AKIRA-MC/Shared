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
    private UUID uniqueId;
    private String reason;
    private long executedAt;
}
