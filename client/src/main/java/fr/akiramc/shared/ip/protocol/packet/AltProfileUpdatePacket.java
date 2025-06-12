package fr.akiramc.shared.ip.protocol.packet;

import fr.akiramc.shared.ip.profile.ClientAltProfile;
import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AltProfileUpdatePacket implements Packet {
    private ClientAltProfile clientProfile;
}
