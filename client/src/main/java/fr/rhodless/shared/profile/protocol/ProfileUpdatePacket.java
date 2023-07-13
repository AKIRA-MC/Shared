package fr.rhodless.shared.profile.protocol;

import fr.rhodless.shared.profile.ClientProfile;
import fr.rhodless.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileUpdatePacket implements Packet {
    private ClientProfile clientProfile;
}
