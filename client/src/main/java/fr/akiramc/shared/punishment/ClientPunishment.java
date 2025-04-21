package fr.akiramc.shared.punishment;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.protocol.discord.Channel;
import fr.akiramc.shared.protocol.discord.DiscordMessagePacket;
import fr.akiramc.shared.protocol.discord.Field;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.util.ObjectDataHelper;
import fr.akiramc.shared.util.TimeUtil;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientPunishment implements Punishment, DataSerializable {
    @SerializedName("_id")
    private UUID id = UUID.randomUUID();
    private UUID player;

    private UUID executor;
    private PunishmentType type;
    private BukkitServerType serverType;
    private String reason;
    private long creationTime = System.currentTimeMillis();
    private List<ClientPunishmentModification> modifications = new ArrayList<>();
    private long duration;
    private boolean valid = true;

    public ClientPunishment(UUID player, UUID executor, PunishmentType type, BukkitServerType serverType, String reason, long duration) {
        this.player = player;
        this.executor = executor;
        this.type = type;
        this.serverType = serverType;
        this.reason = reason;
        this.duration = duration;
    }

    @Override
    public List<PunishmentModification> getModifications() {
        return Collections.unmodifiableList(modifications);
    }

    @Override
    public long getExpirationDate() {
        if (duration == -1L) {
            return -1L;
        } else {
            return creationTime + duration;
        }
    }

    @Override
    public boolean isInvalid() {
        return !valid;
    }

    @Override
    public boolean isValid() {
        return valid && (duration == -1L || System.currentTimeMillis() < getExpirationDate());
    }

    @Override
    public void addModification(PunishmentModification punishmentModification) {
        modifications.add((ClientPunishmentModification) punishmentModification);

        duration = punishmentModification.getNewDuration();

        long oldDuration = punishmentModification.getLastDuration();
        long newDuration = punishmentModification.getNewDuration();
        String oldDurationString = oldDuration == -1L ? "∞" : TimeUtil.compactedDuration(oldDuration);
        String newDurationString = newDuration == -1L ? "∞" : TimeUtil.compactedDuration(newDuration);

        String reason = punishmentModification.getReason();

        String playerName = API.getProfileHandler().getUsername(player);
        String issuerName = API.getProfileHandler().getUsername(punishmentModification.getModifier());

        // discord embed
        DiscordMessagePacket packet = new DiscordMessagePacket(
                Channel.PUNISHMENTS,
                "Modification d'une sanction",
                "Une sanction vient d'être modifiée. Voici toutes les informations à ce sujet.",
                "",
                Arrays.asList(
                        new Field("Joueur", playerName, true),
                        new Field("Sanctionneur", issuerName, true),
                        new Field("Date", TimeUtil.formatDate(System.currentTimeMillis()), true),
                        new Field("Type", type.getName(), true),
                        new Field("Raison", reason, true),
                        new Field("Durée", oldDurationString + " > " + newDurationString, true)
                ),
                Color.MAGENTA
        );
        API.getProtocolHandler().sendPacket(packet);
    }

    @Override
    public void removeModification(UUID modificationId) {
        modifications.removeIf(punishmentModification -> punishmentModification.getId().equals(modificationId));
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(player.getMostSignificantBits());
        output.writeLong(player.getLeastSignificantBits());

        output.writeLong(executor.getMostSignificantBits());
        output.writeLong(executor.getLeastSignificantBits());

        output.writeInt(type.ordinal());
        output.writeInt(serverType.ordinal());
        ObjectDataHelper.writeString(output, reason);
        output.writeLong(creationTime);
        output.writeLong(duration);

        output.writeInt(modifications.size());
        for (ClientPunishmentModification modification : modifications) {
            modification.writeData(output);
        }

        output.writeBoolean(valid);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        player = new UUID(input.readLong(), input.readLong());
        executor = new UUID(input.readLong(), input.readLong());

        type = PunishmentType.values()[input.readInt()];
        serverType = BukkitServerType.values()[input.readInt()];
        reason = ObjectDataHelper.readString(input);
        creationTime = input.readLong();
        duration = input.readLong();

        int modificationsSize = input.readInt();
        for (int i = 0; i < modificationsSize; i++) {
            ClientPunishmentModification modification = new ClientPunishmentModification();
            modification.readData(input);
            modifications.add(modification);
        }

        valid = input.readBoolean();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientPunishment that = (ClientPunishment) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
