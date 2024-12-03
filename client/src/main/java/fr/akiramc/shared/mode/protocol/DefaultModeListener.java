package fr.akiramc.shared.mode.protocol;

import fr.akiramc.shared.mode.ClientMode;
import fr.akiramc.shared.mode.ClientModeHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DefaultModeListener implements PacketListener {
    private final ClientModeHandler modeHandler;

    public void onRemove(ModeRemovePacket packet) {
        modeHandler.getModeMap().remove(packet.getMode().getId().toLowerCase());
    }

    public void onUpdate(ModeUpdatePacket packet) {
        ClientMode mode = packet.getMode();
        modeHandler.getModeMap().put(mode.getId().toLowerCase(), mode);
    }
}
