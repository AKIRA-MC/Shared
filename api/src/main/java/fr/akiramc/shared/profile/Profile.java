package fr.akiramc.shared.profile;

import fr.akiramc.shared.guild.Guild;
import fr.akiramc.shared.i18n.TranslatableLang;
import fr.akiramc.shared.profile.modules.alts.ProfileAlts;
import fr.akiramc.shared.profile.modules.blacklist.ProfileBlacklists;
import fr.akiramc.shared.profile.modules.block.ProfileBlocks;
import fr.akiramc.shared.profile.modules.coins.ProfileCoins;
import fr.akiramc.shared.profile.modules.disguise.ProfileDisguise;
import fr.akiramc.shared.profile.modules.friend.ProfileFriends;
import fr.akiramc.shared.profile.modules.heads.ProfileHeads;
import fr.akiramc.shared.profile.modules.history.ProfileHistory;
import fr.akiramc.shared.profile.modules.inventory.ProfileInventory;
import fr.akiramc.shared.profile.modules.prestige.ProfilePrestige;
import fr.akiramc.shared.profile.modules.rank.ProfileRanks;
import fr.akiramc.shared.profile.modules.settings.ProfileSettings;
import fr.akiramc.shared.profile.modules.staff.ProfileStaff;
import fr.akiramc.shared.profile.modules.twofactor.Profile2fa;
import fr.akiramc.shared.rank.Rank;

import java.util.Collection;
import java.util.UUID;

public interface Profile {
    UUID getUniqueId();

    String getName();

    void setName(String name);

    String getDisplayName();

    String getCurrentIp();

    Collection<String> getIps();

    ProfileSettings getSettings();

    ProfileRanks getRanks();

    ProfileFriends getFriends();

    ProfileBlocks getBlocks();

    ProfileAlts getAlts();

    Profile2fa getTwoFactor();

    ProfileBlacklists getBlacklists();

    ProfileHistory getHistory();

    ProfileInventory getInventory();

    ProfileHeads getHeads();

    ProfileStaff getStaff();

    ProfilePrestige getPrestige();

    ProfileCoins getCoins();

    ProfileDisguise getDisguise();

    long getLastSeen();

    void setLastSeen(long lastSeen);

    long getFirstSeen();

    void setFirstSeen(long firstSeen);

    long getPlayTime();

    void setPlayTime(long playTime);

    int getHosts();

    void setHosts(int hosts);

    int getAsHosts();

    void setAsHosts(int asHosts);

    UUID getGuildId();

    void setGuildId(UUID guildId);

    Guild getGuild();

    String getDiscordId();

    void setDiscordId(String discordId);

    void setCurrentIP(String ip);

    boolean setNewIp(String ip);

    long getCreatedHostTime();

    void setCreatedHostTime(long createdHostTime);

    String getTextureValue();

    void setTextureValue(String texture);

    String getTextureSignature();

    void setTextureSignature(String textureSignature);

    String getDisplayPrefix();

    Rank getDisplayRank();

    String getDisplayTextureValue();

    String getDisplayTextureSignature();

    boolean isDisguiseProfile();

    TranslatableLang getLang();

    void setLang(TranslatableLang lang);
}
