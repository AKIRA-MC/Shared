package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCBlacklist;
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
