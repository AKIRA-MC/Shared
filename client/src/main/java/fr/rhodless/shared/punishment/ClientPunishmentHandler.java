package fr.rhodless.shared.punishment;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import lombok.Getter;

import java.util.*;

@Getter
public class ClientPunishmentHandler implements PunishmentHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, List<ClientPunishment>> punishments;

    public ClientPunishmentHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.punishments = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.PUNISHMENTS_MAP);
    }

    @Override
    public Collection<Punishment> getPunishments(UUID uuid) {
        List<ClientPunishment> punishments = this.punishments.get(uuid);
        if (punishments != null) {
            return Collections.unmodifiableCollection(punishments);
        }

        return Collections.emptyList();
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
    }

    @Override
    public Punishment getActivePunishment(UUID uuid, PunishmentType type) {
        List<ClientPunishment> playerPunishments = punishments.get(uuid);
        if (playerPunishments == null) {
            return null;
        }

        return playerPunishments.stream().filter(punishment -> punishment.getType() == type && punishment.isValid()).findFirst().orElse(null);
    }

    @Override
    public Punishment createPunishment(PunishmentType type, UUID player, UUID executor, String reason) {
        return new ClientPunishment(player, executor, type, reason, -2L);
    }

    @Override
    public Punishment createPunishment(PunishmentType type, UUID player, UUID executor, String reason, long duration) {
        return new ClientPunishment(player, executor, type, reason, duration);
    }
}
