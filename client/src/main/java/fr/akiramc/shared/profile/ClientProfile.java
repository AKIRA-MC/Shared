package fr.akiramc.shared.profile;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import com.mongodb.client.model.Filters;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.guild.Guild;
import fr.akiramc.shared.profile.modules.alts.ClientAlt;
import fr.akiramc.shared.profile.modules.alts.ClientProfileAlts;
import fr.akiramc.shared.profile.modules.blacklist.ClientProfileBlacklists;
import fr.akiramc.shared.profile.modules.block.ClientProfileBlocks;
import fr.akiramc.shared.profile.modules.friend.ClientProfileFriends;
import fr.akiramc.shared.profile.modules.history.ClientProfileHistory;
import fr.akiramc.shared.profile.modules.inventory.ClientProfileInventory;
import fr.akiramc.shared.profile.modules.rank.ClientProfileRanks;
import fr.akiramc.shared.profile.modules.settings.ClientProfileSettings;
import fr.akiramc.shared.profile.modules.twofactor.ClientProfile2fa;
import fr.akiramc.shared.util.HashUtils;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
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
    private String currentIp = "";

    @Expose
    private List<String> ips = new ArrayList<>();

    @Expose
    private ClientProfileSettings settings = new ClientProfileSettings();

    @Expose
    private ClientProfileRanks ranks = new ClientProfileRanks();

    @Expose
    private ClientProfileFriends friends = new ClientProfileFriends();

    @Expose
    private ClientProfileBlocks blocks = new ClientProfileBlocks();

    @Expose
    private ClientProfileAlts alts = new ClientProfileAlts();

    @Expose
    private ClientProfile2fa twoFactor = new ClientProfile2fa();

    @Expose
    private ClientProfileBlacklists blacklists = new ClientProfileBlacklists();

    @Expose
    private ClientProfileHistory history = new ClientProfileHistory();

    @Expose
    private ClientProfileInventory inventory = new ClientProfileInventory();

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
    private boolean staff = false;

    @Expose
    private UUID guildId = null;

    @Expose
    private String discordId = null;

    public ClientProfile(UUID uniqueId, String name) {
        this.uniqueId = uniqueId;
        this.name = name;
    }

    @Override
    public UUID getUniqueId() {
        return uniqueId;
    }

    @Override
    public Guild getGuild() {
        if (guildId == null) {
            return null;
        }

        return API.getGuildHandler().getGuild(guildId);
    }

    @Override
    public void setCurrentIP(String ip) {
        this.currentIp = ip.equals("$undefined") ? "" : HashUtils.hash(ip);
    }

    @Override
    public void setNewIp(String ip) {
        String hash = HashUtils.hash(ip);

        if (!currentIp.equals(hash)) {
            currentIp = hash;
            ips.add(hash);
            this.updateAlts();
        }
    }

    private void updateAlts() {
        ClientAPI clientAPI = ClientAPI.getInstance();

        List<ClientProfile> profiles = clientAPI.getMongoHandler().getProfileCollection()
                .find(ClientProfile.class, Filters.eq("currentIp", this.currentIp))
                .collectList()
                .block();

        if (profiles == null) {
            return;
        }

        for (ClientProfile profile : profiles) {
            if (profile.getUniqueId().equals(uniqueId)) {
                continue;
            }

            if (profile.getAlts().isAlt(uniqueId)) {
                continue;
            }

            profile.getAlts().addAlt(new ClientAlt(uniqueId, currentIp));
            this.getAlts().addAlt(new ClientAlt(profile.getUniqueId(), currentIp));

            clientAPI.getProfileHandler().saveProfile(profile);
        }
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, name);

        ObjectDataHelper.writeString(output, currentIp);
        output.writeInt(ips.size());
        for (String ip : ips) {
            ObjectDataHelper.writeString(output, ip);
        }

        settings.writeData(output);
        ranks.writeData(output);
        friends.writeData(output);
        blocks.writeData(output);
        alts.writeData(output);
        twoFactor.writeData(output);
        blacklists.writeData(output);
        history.writeData(output);
        inventory.writeData(output);

        output.writeLong(lastSeen);
        output.writeLong(firstSeen);
        output.writeLong(playTime);
        output.writeInt(coins);
        output.writeInt(hosts);
        output.writeBoolean(staff);

        ObjectDataHelper.writeString(output, discordId == null ? "$undefined" : discordId);

        output.writeLong(guildId == null ? 0L : guildId.getMostSignificantBits());
        output.writeLong(guildId == null ? 0L : guildId.getLeastSignificantBits());
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        name = ObjectDataHelper.readString(input);

        currentIp = ObjectDataHelper.readString(input);
        int ipsSize = input.readInt();
        for (int i = 0; i < ipsSize; i++) {
            ips.add(ObjectDataHelper.readString(input));
        }

        settings.readData(input);
        ranks.readData(input);
        friends.readData(input);
        blocks.readData(input);
        alts.readData(input);
        twoFactor.readData(input);
        blacklists.readData(input);
        history.readData(input);
        inventory.readData(input);

        lastSeen = input.readLong();
        firstSeen = input.readLong();
        playTime = input.readLong();
        coins = input.readInt();
        hosts = input.readInt();
        staff = input.readBoolean();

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

    public void postProcess() {
        if (alts == null) {
            alts = new ClientProfileAlts();
        }

        if (twoFactor == null) {
            twoFactor = new ClientProfile2fa();
        }

        if (inventory == null) {
            inventory = new ClientProfileInventory();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientProfile that = (ClientProfile) o;

        return uniqueId.equals(that.uniqueId);
    }

    @Override
    public int hashCode() {
        return uniqueId.hashCode();
    }
}
