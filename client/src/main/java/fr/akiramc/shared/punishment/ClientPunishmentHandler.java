package fr.akiramc.shared.punishment;

import com.hazelcast.collection.IList;
import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.alts.Alt;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.protocol.discord.Channel;
import fr.akiramc.shared.protocol.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.discord.Field;
import fr.akiramc.shared.punishment.protocol.*;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.util.TimeUtil;
import lombok.Getter;

import java.awt.*;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

@Getter
public class ClientPunishmentHandler implements PunishmentHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, List<ClientPunishment>> punishments;
    private final IList<UUID> screenshare;

    public ClientPunishmentHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.punishments = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.PUNISHMENTS_MAP);
        this.screenshare = clientAPI.getHazelcastHandler().getList(HazelcastHandler.SCREENSHARE_LIST);

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();
        protocolHandler.registerAdapter(PunishmentAddPacket.class, null);
        protocolHandler.registerAdapter(PunishmentRemovePacket.class, null);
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

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();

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
        protocolHandler.sendPacket(packet);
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

        Profile profile = clientAPI.getProfileHandler().loadProfile(uuid);

        if (profile != null) {
            for (Alt alt : profile.getAlts().getAlts()) {
                if (punishments.containsKey(alt.getUniqueId())) {
                    playerPunishments.addAll(punishments.get(alt.getUniqueId()));
                }
            }
        }

        return playerPunishments.stream().filter(ClientPunishment::isValid).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason) {
        return new ClientPunishment(player, executor, type, serverType, reason, -2L);
    }

    @Override
    public Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason, long duration) {
        return new ClientPunishment(player, executor, type, serverType, reason, duration);
    }

    @Override
    public boolean isScreenShare(UUID uniqueId) {
        return screenshare.contains(uniqueId);
    }

    @Override
    public void addScreenShare(UUID uniqueId) {
        if (!screenshare.contains(uniqueId)) {
            screenshare.add(uniqueId);
        }
    }

    @Override
    public void removeScreenShare(UUID uniqueId) {
        screenshare.remove(uniqueId);
    }

    @Override
    public List<UUID> getScreenShare() {
        return Collections.unmodifiableList(screenshare);
    }
}
