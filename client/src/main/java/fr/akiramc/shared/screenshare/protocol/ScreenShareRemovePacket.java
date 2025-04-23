package fr.akiramc.shared.screenshare.protocol;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.screenshare.ClientScreenShare;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ScreenShareRemovePacket implements Packet {
    private final ClientScreenShare screenShare;
}
