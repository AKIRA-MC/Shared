package fr.akiramc.shared.punishment.protocol.listener;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.punishment.event.list.PunishmentAddEvent;
import fr.akiramc.shared.punishment.event.list.PunishmentRemoveEvent;
import fr.akiramc.shared.punishment.event.list.PunishmentUpdateEvent;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentAddPacket;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentRemovePacket;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentUpdatePacket;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PunishmentListener implements PacketListener {
    private final ClientAPI clientAPI;

    @IncomingPacketHandler
    public void onAdd(PunishmentAddPacket packet) {
        clientAPI.getEventHandler().callEvent(new PunishmentAddEvent(packet.getPunishment()));
    }

    @IncomingPacketHandler
    public void onUpdate(PunishmentUpdatePacket packet) {
        clientAPI.getEventHandler().callEvent(new PunishmentUpdateEvent(packet.getPunishment()));
    }

    @IncomingPacketHandler
    public void onRemove(PunishmentRemovePacket packet) {
        clientAPI.getEventHandler().callEvent(new PunishmentRemoveEvent(packet.getPunishment()));
    }
}
