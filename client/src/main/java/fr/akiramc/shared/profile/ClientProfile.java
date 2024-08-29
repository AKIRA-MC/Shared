package fr.akiramc.shared.profile;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import com.mongodb.client.model.Filters;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.guild.Guild;
import fr.akiramc.shared.i18n.TranslatableLang;
import fr.akiramc.shared.profile.modules.alts.ClientAlt;
import fr.akiramc.shared.profile.modules.alts.ClientProfileAlts;
import fr.akiramc.shared.profile.modules.blacklist.ClientProfileBlacklists;
import fr.akiramc.shared.profile.modules.block.ClientProfileBlocks;
import fr.akiramc.shared.profile.modules.coins.ClientProfileCoins;
import fr.akiramc.shared.profile.modules.disguise.ClientProfileDisguise;
import fr.akiramc.shared.profile.modules.friend.ClientProfileFriends;
import fr.akiramc.shared.profile.modules.heads.ClientProfileHeads;
import fr.akiramc.shared.profile.modules.history.ClientProfileHistory;
import fr.akiramc.shared.profile.modules.inventory.ClientProfileInventory;
import fr.akiramc.shared.profile.modules.prestige.ClientProfilePrestige;
import fr.akiramc.shared.profile.modules.rank.ClientProfileRanks;
import fr.akiramc.shared.profile.modules.settings.ClientProfileSettings;
import fr.akiramc.shared.profile.modules.staff.ClientProfileStaff;
import fr.akiramc.shared.profile.modules.twofactor.ClientProfile2fa;
import fr.akiramc.shared.rank.Rank;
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
    @SerializedName("_id")
    private UUID uniqueId;
    private String name;

    private String currentIp = "";
    private List<String> ips = new ArrayList<>();

    private ClientProfileSettings settings = new ClientProfileSettings();
    private ClientProfileRanks ranks = new ClientProfileRanks();
    private ClientProfileFriends friends = new ClientProfileFriends();
    private ClientProfileBlocks blocks = new ClientProfileBlocks();
    private ClientProfileAlts alts = new ClientProfileAlts();
    private ClientProfile2fa twoFactor = new ClientProfile2fa();
    private ClientProfileBlacklists blacklists = new ClientProfileBlacklists();
    private ClientProfileHistory history = new ClientProfileHistory();
    private ClientProfileInventory inventory = new ClientProfileInventory();
    private ClientProfilePrestige prestige = new ClientProfilePrestige();
    private ClientProfileCoins coins = new ClientProfileCoins();
    private ClientProfileHeads heads = new ClientProfileHeads();
    private ClientProfileStaff staff = new ClientProfileStaff();
    private ClientProfileDisguise disguise = new ClientProfileDisguise();

    private long lastSeen = -1L;
    private long firstSeen = -1L;
    private long playTime = -1L;

    private int hosts = 0;
    private int asHosts = 0;

    private UUID guildId = null;
    private String discordId = ClientAPI.DEV ? "000000000000000000" : null;

    private long createdHostTime = -1;

    @SerializedName("texture")
    private String textureValue = null;
    private String textureSignature = null;

    private TranslatableLang lang = TranslatableLang.FR;
    private String lastGameServer = null;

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
    public boolean setNewIp(String ip) {
        String hash = HashUtils.hash(ip);

        if (!currentIp.equals(hash)) {
            currentIp = hash;
            if (!ips.contains(hash)) {
                ips.add(hash);
            }
            this.updateAlts();
            return true;
        }
        return false;
    }

    public void updateAlts() {
        ClientAPI clientAPI = ClientAPI.getInstance();

        List<ClientProfile> profiles = clientAPI.getMongoHandler().getProfileCollection()
                .find(ClientProfile.class, Filters.eq("currentIp", this.currentIp))
                .collectList().block();

        if (profiles == null) {
            return;
        }

        for (ClientProfile profile : profiles) {
            if (profile.getUniqueId().equals(uniqueId) || profile.getAlts().isAlt(uniqueId)) {
                continue;
            }

            long matchedTime = System.currentTimeMillis();
            profile.getAlts().addAlt(new ClientAlt(uniqueId, currentIp, matchedTime));
            this.getAlts().addAlt(new ClientAlt(profile.getUniqueId(), currentIp, matchedTime));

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
        prestige.writeData(output);
        coins.writeData(output);
        staff.writeData(output);
        disguise.writeData(output);

        output.writeLong(lastSeen);
        output.writeLong(firstSeen);
        output.writeLong(playTime);
        output.writeInt(hosts);
        output.writeInt(asHosts);

        ObjectDataHelper.writeString(output, discordId == null ? "$undefined" : discordId);

        output.writeLong(guildId == null ? 0L : guildId.getMostSignificantBits());
        output.writeLong(guildId == null ? 0L : guildId.getLeastSignificantBits());

        output.writeLong(createdHostTime);

        ObjectDataHelper.writeString(output, textureValue == null ? "$undefined" : textureValue);
        ObjectDataHelper.writeString(output, textureSignature == null ? "$undefined" : textureSignature);

        ObjectDataHelper.writeString(output, lang == null ? "fr" : lang.identifier());
        ObjectDataHelper.writeString(output, lastGameServer == null ? "$undefined" : lastGameServer);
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
        prestige.readData(input);
        coins.readData(input);
        staff.readData(input);
        disguise.readData(input);

        lastSeen = input.readLong();
        firstSeen = input.readLong();
        playTime = input.readLong();
        hosts = input.readInt();
        asHosts = input.readInt();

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

        createdHostTime = input.readLong();

        String textureValue = ObjectDataHelper.readString(input);
        if (textureValue.equals("$undefined")) {
            this.textureValue = null;
        } else {
            this.textureValue = textureValue;
        }

        String textureSignature = ObjectDataHelper.readString(input);
        if (textureSignature.equals("$undefined")) {
            this.textureSignature = null;
        } else {
            this.textureSignature = textureSignature;
        }

        String langId = ObjectDataHelper.readString(input);
        lang = TranslatableLang.getFromIdentifier(langId);

        String lastGameServer = ObjectDataHelper.readString(input);
        if (lastGameServer.equals("$undefined")) {
            this.lastGameServer = null;
        } else {
            this.lastGameServer = lastGameServer;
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

        if (heads == null) {
            heads = new ClientProfileHeads();
        }

        if (staff == null) {
            staff = new ClientProfileStaff();
        }

        if (prestige == null) {
            prestige = new ClientProfilePrestige();
        }

        if (coins == null) {
            coins = new ClientProfileCoins();
        }

        if (lang == null) {
            lang = TranslatableLang.FR;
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
    public String getDisplayName() {
        return disguise.isDisguised() ? disguise.getName() : name;
    }

    @Override
    public String getDisplayPrefix() {
        if (disguise.isDisguised()) {
            return API.getRankHandler().getDefaultGrant().getRank().getPrefix();
        }

        return ranks.getActiveGrant().getRank().getPrefix();
    }

    @Override
    public Rank getDisplayRank() {
        if (disguise.isDisguised()) {
            return API.getRankHandler().getDefaultGrant().getRank();
        }

        return ranks.getActiveGrant().getRank();
    }

    @Override
    public String getDisplayTextureSignature() {
        if (disguise.isDisguised()) {
            return disguise.getTextureSignature();
        }

        return textureSignature;
    }

    @Override
    public String getDisplayTextureValue() {
        if (disguise.isDisguised()) {
            return disguise.getTextureValue();
        }

        return textureValue;
    }

    @Override
    public boolean isDisguiseProfile() {
        return ClientAPI.getInstance().getProfileHandler().getDisguiseFakeProfilesUniqueId().containsKey(this.uniqueId);
    }

    @Override
    public int hashCode() {
        return uniqueId.hashCode();
    }
}
