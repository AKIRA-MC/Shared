package fr.akiramc.shared.cup.scratti.protocol;

import fr.akiramc.shared.cup.scratti.ScrattiTeam;
import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class TeamUpdatePacket implements Packet {
    private final ScrattiTeam team;
    private final boolean delete;
}
