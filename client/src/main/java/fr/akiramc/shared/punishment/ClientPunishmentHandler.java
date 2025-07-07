package fr.akiramc.shared.punishment;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.ip.alt.Alt;
import fr.akiramc.shared.ip.profile.AltProfile;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.punishment.protocol.listener.PunishmentListener;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentAddPacket;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentRemovePacket;
import fr.akiramc.shared.punishment.protocol.packet.PunishmentUpdatePacket;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
public class ClientPunishmentHandler implements PunishmentHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, List<ClientPunishment>> punishments;

    public ClientPunishmentHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.punishments = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.PUNISHMENTS_MAP);

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();

        PunishmentListener punishmentListener = new PunishmentListener(clientAPI);
        protocolHandler.registerAdapter(PunishmentAddPacket.class, punishmentListener);
        protocolHandler.registerAdapter(PunishmentRemovePacket.class, punishmentListener);
        protocolHandler.registerAdapter(PunishmentUpdatePacket.class, punishmentListener);
    }

    @Override
    public Collection<Punishment> getPunishments(UUID uuid) {
        List<Punishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        return playerPunishments;
    }

    @Override
    public void addPunishment(Punishment punishment) {
        List<ClientPunishment> playerPunishments = punishments.get(punishment.getPlayer());
        if (playerPunishments == null) {
            playerPunishments = new ArrayList<>();
        }

        playerPunishments.add((ClientPunishment) punishment);
        punishments.putAsync(punishment.getPlayer(), playerPunishments);

        clientAPI.getMongoHandler().getPunishmentsCollection().savePunishment((ClientPunishment) punishment).subscribe();

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();
        protocolHandler.sendPacket(new PunishmentAddPacket((ClientPunishment) punishment));
    }

    @Override
    public void removePunishment(Punishment punishment) {
        List<ClientPunishment> playerPunishments = punishments.get(punishment.getPlayer());
        if (playerPunishments == null) {
            return;
        }

        playerPunishments.remove((ClientPunishment) punishment);
        punishments.putAsync(punishment.getPlayer(), playerPunishments);

        clientAPI.getMongoHandler().getPunishmentsCollection().deletePunishment(punishment.getId()).subscribe();
        API.getProtocolHandler().sendPacket(new PunishmentRemovePacket((ClientPunishment) punishment));
    }

    @Override
    public void updatePunishment(Punishment punishment) {
        List<ClientPunishment> playerPunishments = punishments.get(punishment.getPlayer());
        if (playerPunishments == null) {
            return;
        }

        playerPunishments.removeIf(punishment1 -> punishment1.getId().equals(punishment.getId()));
        playerPunishments.add((ClientPunishment) punishment);
        punishments.putAsync(punishment.getPlayer(), playerPunishments);

        clientAPI.getMongoHandler().getPunishmentsCollection().savePunishment((ClientPunishment) punishment).subscribe();
        API.getProtocolHandler().sendPacket(new PunishmentUpdatePacket((ClientPunishment) punishment));
    }

    @Override
    public Punishment getActivePunishment(UUID uuid, PunishmentType type) {
        return getActivePunishments(uuid, type).stream().findFirst().orElse(null);
    }

    @Override
    public List<Punishment> getActivePunishments(UUID uuid, PunishmentType type) {
        return getActivePunishments(uuid).stream()
                .filter(punishment -> punishment.getType() == type && punishment.isValid()).toList();
    }

    @Override
    public List<Punishment> getActivePunishments(UUID uuid) {
        List<ClientPunishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        return playerPunishments.stream()
                .filter(ClientPunishment::isValid).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public Punishment getActivePunishmentWithAlts(UUID uuid, PunishmentType type) {
        return getActivePunishmentsWithAlts(uuid, type).stream().findFirst().orElse(null);
    }

    @Override
    public List<Punishment> getActivePunishmentsWithAlts(UUID uuid, PunishmentType type) {
        return getActivePunishmentsWithAlts(uuid).stream().filter(punishment -> punishment.getType() == type).toList();
    }

    @Override
    public List<Punishment> getActivePunishmentsWithAlts(UUID uuid) {
        List<ClientPunishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        AltProfile profile = clientAPI.getIpHandler().loadAltProfile(uuid);

        if (profile != null) {
            for (Alt alt : profile.getAlts()) {
                if (alt.isUnlinked()) {
                    continue;
                }

                if (punishments.containsKey(alt.getTargetId())) {
                    playerPunishments.addAll(punishments.get(alt.getTargetId()));
                }
            }
        }

        return playerPunishments.stream().filter(ClientPunishment::isValid).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public Punishment loadPunishment(UUID id) {
        return clientAPI.getMongoHandler().getPunishmentsCollection().loadPunishment(id).block();
    }

    @Override
    public Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason) {
        return new ClientPunishment(player, executor, type, serverType, reason, -2L);
    }

    @Override
    public Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason, long duration) {
        return new ClientPunishment(player, executor, type, serverType, reason, duration);
    }
}
