package fr.akiramc.shared.profile.modules.alts;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class ClientAlt implements Alt {
    private final UUID uniqueId;
    private final String matchedIp;
    private final long matchedTime;
}
