package fr.akiramc.shared.cup.scratti.protocol;

import fr.akiramc.shared.cup.scratti.ScrattiCup;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TeamUpdateListener implements PacketListener {
    private final ScrattiCup scrattiCup;

    @IncomingPacketHandler
    public void onReceive(TeamUpdatePacket packet) {
        if (packet.isDelete()) {
            scrattiCup.getTeamsMap().remove(packet.getTeam().getName());
        } else {
            scrattiCup.getTeamsMap().put(packet.getTeam().getName(), packet.getTeam());
        }
    }
}
