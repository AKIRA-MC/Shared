package fr.akiramc.shared.profile.protocol;

import fr.akiramc.shared.profile.ClientProfile;
import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileUpdatePacket implements Packet {
    private ClientProfile clientProfile;
}
