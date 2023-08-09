package fr.rhodless.shared.profile;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.API;
import fr.rhodless.shared.guild.Guild;
import fr.rhodless.shared.profile.modules.block.ClientProfileBlocks;
import fr.rhodless.shared.profile.modules.friend.ClientProfileFriends;
import fr.rhodless.shared.profile.modules.rank.ClientProfileRanks;
import fr.rhodless.shared.profile.modules.settings.ClientProfileSettings;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfile implements Profile, DataSerializable {
    @Expose
    @SerializedName("_id")
    private UUID uniqueId;

    @Expose
    private String name;

    @Expose
    private ClientProfileSettings settings = new ClientProfileSettings();

    @Expose
    private ClientProfileRanks ranks = new ClientProfileRanks();

    @Expose
    private ClientProfileFriends friends = new ClientProfileFriends();

    @Expose
    private ClientProfileBlocks blocks = new ClientProfileBlocks();

    @Expose
    private long lastSeen = -1L;

    @Expose
    private long firstSeen = -1L;

    @Expose
    private long playTime = -1L;

    @Expose
    private int coins = 2000;

    @Expose
    private int hosts = 0;

    @Expose
    private UUID guildId;
    
    @Expose
    private String discordId = null;

    @Override
    public UUID getUniqueId() {
        return uniqueId;
    }

    public ClientProfile(UUID uniqueId, String name) {
        this.uniqueId = uniqueId;
        this.name = name;
    }

    @Override
    public Guild getGuild() {
        if (guildId == null) {
            return null;
        }

        return API.getGuildHandler().getGuild(guildId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, name);

        settings.writeData(output);
        ranks.writeData(output);
        friends.writeData(output);
        blocks.writeData(output);

        output.writeLong(lastSeen);
        output.writeLong(firstSeen);
        output.writeLong(playTime);
        output.writeInt(coins);
        output.writeInt(hosts);

        ObjectDataHelper.writeString(output, discordId == null ? "$undefined" : discordId);

        output.writeLong(guildId == null ? 0 : guildId.getMostSignificantBits());
        output.writeLong(guildId == null ? 0 : guildId.getLeastSignificantBits());
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        name = ObjectDataHelper.readString(input);

        settings.readData(input);
        ranks.readData(input);
        friends.readData(input);
        blocks.readData(input);

        lastSeen = input.readLong();
        firstSeen = input.readLong();
        playTime = input.readLong();
        coins = input.readInt();
        hosts = input.readInt();

        String discordId = ObjectDataHelper.readString(input);
        if (discordId.equals("$undefined")) {
            this.discordId = null;
        } else {
            this.discordId = discordId;
        }

        UUID guildId = new UUID(input.readLong(), input.readLong());
        if (guildId.equals(new UUID(0, 0))) {
            this.guildId = null;
        } else {
            this.guildId = guildId;
        }
    }
}
