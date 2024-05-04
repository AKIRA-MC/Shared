package fr.akiramc.shared.punishment;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.alts.Alt;
import fr.akiramc.shared.protocol.packets.discord.Channel;
import fr.akiramc.shared.protocol.packets.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.packets.discord.Field;
import fr.akiramc.shared.util.TimeUtil;
import lombok.Getter;

import java.awt.*;
import java.util.List;
import java.util.*;

@Getter
public class ClientPunishmentHandler implements PunishmentHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, List<ClientPunishment>> punishments;

    public ClientPunishmentHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.punishments = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.PUNISHMENTS_MAP);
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
    public Collection<Punishment> getAllPunishments(UUID uuid) {
        List<Punishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        Profile profile = clientAPI.getProfileHandler().loadProfile(uuid);

        if (profile != null) {
            for (Alt alt : profile.getAlts().getAlts()) {
                if (punishments.containsKey(alt.getUniqueId())) {
                    playerPunishments.addAll(punishments.get(alt.getUniqueId()));
                }
            }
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

        String playerName = clientAPI.getProfileHandler().getUsername(punishment.getPlayer());
        String issuerName = punishment.getExecutor().getLeastSignificantBits() == 0L ? "Console" :
                clientAPI.getProfileHandler().getUsername(punishment.getExecutor());

        // discord embed
        DiscordMessagePacket packet = new DiscordMessagePacket(
                Channel.PUNISHMENTS,
                "Nouvelle Sanction",
                "Une nouvelle sanction vient d'être ajoutée. Voici les informations sur la sanction.",
                "",
                Arrays.asList(
                        new Field("Joueur", playerName, true),
                        new Field("Sanctionneur", issuerName, true),
                        new Field("Date", TimeUtil.formatDate(System.currentTimeMillis()), true),
                        new Field("Type", punishment.getType().getName(), true),
                        new Field("Raison", punishment.getReason(), true),
                        new Field("Durée", punishment.getDuration() == -1L ? "∞" :
                                TimeUtil.compactedDuration(punishment.getDuration()), true)
                ),
                Color.GREEN
        );
        API.getProtocolHandler().sendPacket(packet);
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
        List<ClientPunishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        return playerPunishments.stream().filter(punishment -> punishment.getType() == type && punishment.isValid())
                .findFirst().orElse(null);
    }

    @Override
    public Punishment getActivePunishmentWithAlts(UUID uuid, PunishmentType type) {
        List<ClientPunishment> playerPunishments = new ArrayList<>();

        if (punishments.containsKey(uuid)) {
            playerPunishments.addAll(punishments.get(uuid));
        }

        Profile profile = clientAPI.getProfileHandler().loadProfile(uuid);

        if (profile != null) {
            for (Alt alt : profile.getAlts().getAlts()) {
                if (punishments.containsKey(alt.getUniqueId())) {
                    playerPunishments.addAll(punishments.get(alt.getUniqueId()));
                }
            }
        }

        return playerPunishments.stream().filter(punishment -> punishment.getType() == type && punishment.isValid())
                .findFirst().orElse(null);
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
