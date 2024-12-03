package fr.akiramc.shared.mode.npc;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientModeNPC implements ModeNPC {
    private boolean enable = false;
    private double x = 0;
    private double y = 0;
    private double z = 0;

    private float yaw = 0.0F;
    private float pitch = 0.0F;

    private String textureValue = "";
    private String textureSignature = "";
}
