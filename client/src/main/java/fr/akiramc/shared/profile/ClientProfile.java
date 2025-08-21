package fr.akiramc.shared.profile;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.guild.Guild;
import fr.akiramc.shared.i18n.TranslationLang;
import fr.akiramc.shared.profile.modules.achievement.ClientProfileAchievement;
import fr.akiramc.shared.profile.modules.block.ClientProfileBlocks;
import fr.akiramc.shared.profile.modules.coins.ClientProfileCoins;
import fr.akiramc.shared.profile.modules.cosmetic.ClientProfileCosmetics;
import fr.akiramc.shared.profile.modules.data.ClientProfileRawData;
import fr.akiramc.shared.profile.modules.disguise.ClientProfileDisguise;
import fr.akiramc.shared.profile.modules.friend.ClientProfileFriends;
import fr.akiramc.shared.profile.modules.heads.ClientProfileHeads;
import fr.akiramc.shared.profile.modules.inventory.ClientProfileInventory;
import fr.akiramc.shared.profile.modules.level.ClientProfileLevel;
import fr.akiramc.shared.profile.modules.lootbox.ClientProfileLootBoxes;
import fr.akiramc.shared.profile.modules.rank.ClientProfileRanks;
import fr.akiramc.shared.profile.modules.settings.ClientProfileSettings;
import fr.akiramc.shared.profile.modules.staff.ClientProfileStaff;
import fr.akiramc.shared.profile.modules.twofactor.ClientProfile2fa;
import fr.akiramc.shared.rank.Rank;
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

    private ClientProfileSettings settings = new ClientProfileSettings();
    private ClientProfileRanks ranks = new ClientProfileRanks();
    private ClientProfileFriends friends = new ClientProfileFriends();
    private ClientProfileBlocks blocks = new ClientProfileBlocks();
    private ClientProfile2fa twoFactor = new ClientProfile2fa();
    private ClientProfileInventory inventory = new ClientProfileInventory();
    private ClientProfileLevel level = new ClientProfileLevel();
    private ClientProfileCoins coins = new ClientProfileCoins();
    private ClientProfileHeads heads = new ClientProfileHeads();
    private ClientProfileStaff staff = new ClientProfileStaff();
    private ClientProfileDisguise disguise = new ClientProfileDisguise();
    private ClientProfileRawData rawData = new ClientProfileRawData();
    private ClientProfileAchievement achievement = new ClientProfileAchievement();
    private ClientProfileCosmetics cosmetics = new ClientProfileCosmetics();
    private ClientProfileLootBoxes lootBoxes = new ClientProfileLootBoxes();

    private long lastLogin = -1L;
    private long lastSeen = -1L;
    private long firstSeen = -1L;
    private long playTime = -1L;

    private int hosts = 0;

    private UUID guildId = null;
    private String discordId = ClientAPI.DEV || ClientAPI.BETA ? "000000000000000000" : null;

    private long createdHostTime = -1;

    @SerializedName("texture")
    private String textureValue = null;
    private String textureSignature = null;

    private TranslationLang lang = TranslationLang.FR;

    private boolean vpnBypass = false;

    private boolean choseLang = false;

    private int loginStreak = 0;

    private List<String> unlockedRoles = new ArrayList<>();

    private int practiceStatsReset = 0;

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
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, name);

        settings.writeData(output);
        ranks.writeData(output);
        friends.writeData(output);
        blocks.writeData(output);
        twoFactor.writeData(output);
        inventory.writeData(output);
        level.writeData(output);
        coins.writeData(output);
        staff.writeData(output);
        disguise.writeData(output);
        rawData.writeData(output);
        achievement.writeData(output);
        cosmetics.writeData(output);
        lootBoxes.writeData(output);

        output.writeLong(lastLogin);
        output.writeLong(lastSeen);
        output.writeLong(firstSeen);
        output.writeLong(playTime);
        output.writeInt(hosts);

        ObjectDataHelper.writeString(output, discordId == null ? "$undefined" : discordId);

        output.writeLong(guildId == null ? 0L : guildId.getMostSignificantBits());
        output.writeLong(guildId == null ? 0L : guildId.getLeastSignificantBits());

        output.writeLong(createdHostTime);

        ObjectDataHelper.writeString(output, textureValue == null ? "$undefined" : textureValue);
        ObjectDataHelper.writeString(output, textureSignature == null ? "$undefined" : textureSignature);

        ObjectDataHelper.writeString(output, lang == null ? "fr" : lang.identifier());

        output.writeBoolean(vpnBypass);
        output.writeBoolean(choseLang);
        output.writeInt(loginStreak);

        output.writeInt(unlockedRoles.size());
        for (String role : unlockedRoles) {
            ObjectDataHelper.writeString(output, role);
        }

        output.writeInt(practiceStatsReset);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        name = ObjectDataHelper.readString(input);

        settings.readData(input);
        ranks.readData(input);
        friends.readData(input);
        blocks.readData(input);
        twoFactor.readData(input);
        inventory.readData(input);
        level.readData(input);
        coins.readData(input);
        staff.readData(input);
        disguise.readData(input);
        rawData.readData(input);
        achievement.readData(input);
        cosmetics.readData(input);
        lootBoxes.readData(input);

        lastLogin = input.readLong();
        lastSeen = input.readLong();
        firstSeen = input.readLong();
        playTime = input.readLong();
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
        lang = TranslationLang.getFromIdentifier(langId);

        this.vpnBypass = input.readBoolean();

        try {
            this.choseLang = input.readBoolean();
        } catch (IOException e) {
            this.choseLang = false;
        }

        try {
            this.loginStreak = input.readInt();
        } catch (IOException e) {
            this.loginStreak = 0;
        }

        unlockedRoles = new ArrayList<>();
        int unlockedRolesSize = input.readInt();
        for (int i = 0; i < unlockedRolesSize; i++) {
            String role = ObjectDataHelper.readString(input);
            unlockedRoles.add(role);
        }

        practiceStatsReset = input.readInt();
    }

    public void postProcess() {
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
    public void addUnlockedRole(String role) {
        if (!unlockedRoles.contains(role)) {
            unlockedRoles.add(role);
        }
    }

    @Override
    public void removeUnlockedRole(String role) {
        unlockedRoles.remove(role);
    }

    @Override
    public int hashCode() {
        return uniqueId.hashCode();
    }


}
