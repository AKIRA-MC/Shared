package fr.akiramc.shared.profile;

import fr.akiramc.shared.guild.Guild;
import fr.akiramc.shared.i18n.TranslatableLang;
import fr.akiramc.shared.profile.modules.alts.ProfileAlts;
import fr.akiramc.shared.profile.modules.blacklist.ProfileBlacklists;
import fr.akiramc.shared.profile.modules.block.ProfileBlocks;
import fr.akiramc.shared.profile.modules.coins.ProfileCoins;
import fr.akiramc.shared.profile.modules.data.ProfileRawData;
import fr.akiramc.shared.profile.modules.disguise.ProfileDisguise;
import fr.akiramc.shared.profile.modules.friend.ProfileFriends;
import fr.akiramc.shared.profile.modules.heads.ProfileHeads;
import fr.akiramc.shared.profile.modules.match.ProfileMatch;
import fr.akiramc.shared.profile.modules.inventory.ProfileInventory;
import fr.akiramc.shared.profile.modules.prestige.ProfilePrestige;
import fr.akiramc.shared.profile.modules.rank.ProfileRanks;
import fr.akiramc.shared.profile.modules.settings.ProfileSettings;
import fr.akiramc.shared.profile.modules.staff.ProfileStaff;
import fr.akiramc.shared.profile.modules.twofactor.Profile2fa;
import fr.akiramc.shared.rank.Rank;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * This interface represents the profile of a player
 */
public interface Profile {
    /**
     * Returns the unique id of the player
     *
     * @return The unique id of the player
     */
    UUID getUniqueId();

    /**
     * This method will always return the original name of the player
     *
     * @return The name of the player
     */
    String getName();

    /**
     * Sets the name of the player
     *
     * @param name The name to set
     */
    void setName(String name);

    /**
     * This method will return the display name of the player, if the player is disguised
     * it will return the disguised name
     *
     * @return The display name of the player
     */
    String getDisplayName();

    /**
     * Returns the hash of the current ip of the player
     *
     * @return The current ip of the player
     */
    String getCurrentIp();

    /**
     * Returns the hashed ips of the player
     *
     * @return The ips of the player
     */
    Collection<String> getIps();

    /**
     * The settings of the player
     *
     * @return The settings of the player
     */
    ProfileSettings getSettings();

    /**
     * The ranks of the player
     *
     * @return The ranks of the player
     */
    ProfileRanks getRanks();

    /**
     * The friends of the player
     *
     * @return The friends of the player
     */
    ProfileFriends getFriends();

    /**
     * The blocks of the player
     *
     * @return The blocks of the player
     */
    ProfileBlocks getBlocks();

    /**
     * The alts of the player
     *
     * @return The alts of the player
     */
    ProfileAlts getAlts();

    /**
     * The two factor authentication of the player
     *
     * @return The two factor authentication of the player
     */
    Profile2fa getTwoFactor();

    /**
     * The blacklists of the player
     *
     * @return The blacklists of the player
     */
    ProfileBlacklists getBlacklists();

    /**
     * The match of the player
     *
     * @return The match of the player
     */
    ProfileMatch getMatch();

    /**
     * The inventory of the player
     *
     * @return The inventory of the player
     */
    ProfileInventory getInventory();

    /**
     * The heads of the player
     *
     * @return The heads of the player
     */
    ProfileHeads getHeads();

    /**
     * The staff of the player
     *
     * @return The staff of the player
     */
    ProfileStaff getStaff();

    /**
     * The prestige of the player
     *
     * @return The prestige of the player
     */
    ProfilePrestige getPrestige();

    /**
     * The coins of the player
     *
     * @return The coins of the player
     */
    ProfileCoins getCoins();

    /**
     * The current disguise of the player (not null even if the player is not disguised)
     *
     * @return The current disguise of the player (not null even if the player is not disguised)
     */
    ProfileDisguise getDisguise();

    /**
     * The raw data of the player
     *
     * @return The raw data of the player
     */
    ProfileRawData getRawData();

    /**
     * The last time the player was seen
     *
     * @return The last time the player was seen
     */
    long getLastSeen();

    /**
     * The last seen to set
     *
     * @param lastSeen The last seen to set
     */
    void setLastSeen(long lastSeen);

    /**
     * The first time the player was seen
     *
     * @return The first time the player was seen
     */
    long getFirstSeen();

    /**
     * The first seen to set
     *
     * @param firstSeen The first seen to set
     */
    void setFirstSeen(long firstSeen);

    /**
     * The play time of the player
     *
     * @return The play time of the player
     */
    long getPlayTime();

    /**
     * The play time to set
     *
     * @param playTime The play time to set
     */
    void setPlayTime(long playTime);

    /**
     * The total hosts of the player
     *
     * @return The total hosts of the player
     */
    int getHosts();

    /**
     * The total hosts to set
     *
     * @param hosts The total hosts to set
     */
    void setHosts(int hosts);

    /**
     * The all-stars hosts of the player
     *
     * @return The all-stars hosts of the player
     */
    int getAsHosts();

    /**
     * The all-stars hosts to set
     *
     * @param asHosts The all-stars hosts to set
     */
    void setAsHosts(int asHosts);

    /**
     * The guild id of the player (may be null)
     *
     * @return The guild id of the player (may be null)
     */
    UUID getGuildId();

    /**
     * The guild id to set
     *
     * @param guildId The guild id to set
     */
    void setGuildId(UUID guildId);

    /**
     * Returns the guild of the player
     * If the player has a guild but isn't online, the guild will be null as it's not loaded
     * Use {@link fr.akiramc.shared.guild.GuildHandler#loadGuild(UUID, Consumer)} to load the guild of the player
     * using the {@link #getGuildId()}
     *
     * @return The guild of the player (may be null)
     */
    Guild getGuild();

    /**
     * If the player has not linked his discord account, this will return null or an empty string
     *
     * @return The discord id of the player
     */
    String getDiscordId();

    /**
     * The discord id to set
     *
     * @param discordId The discord id to set
     */
    void setDiscordId(String discordId);

    /**
     * The (non-hashed) ip to add
     *
     * @param ip The (non-hashed) ip to add
     */
    void setCurrentIP(String ip);

    /**
     * Returns if the ip was added and if it the alts should be checked
     *
     * @param ip The (non-hashed) ip to add
     * @return If the ip was added and if it the alts should be checked
     */
    boolean setNewIp(String ip);

    /**
     * The last time the profile created a server
     *
     * @return The last time the profile created a server
     */
    long getCreatedHostTime();

    /**
     * The last time the profile created a server
     *
     * @param createdHostTime The last time the profile created a server
     */
    void setCreatedHostTime(long createdHostTime);

    /**
     * The skin texture value of the player
     *
     * @return The skin texture value of the player
     */
    String getTextureValue();

    /**
     * The texture value to set
     *
     * @param texture The texture value to set
     */
    void setTextureValue(String texture);

    /**
     * The skin texture signature of the player
     *
     * @return The skin texture signature of the player
     */
    String getTextureSignature();

    /**
     * The texture signature to set
     *
     * @param textureSignature The texture signature to set
     */
    void setTextureSignature(String textureSignature);

    /**
     * If the player is disguised, this will return the display prefix of the disguise
     * If the player is not disguised, this will return the display prefix of the player
     *
     * @return The display prefix of the player
     */
    String getDisplayPrefix();

    /**
     * If the player is disguised, this will return the display rank of the disguise
     * If the player is not disguised, this will return the display rank of the player
     *
     * @return The display rank of the player
     */
    Rank getDisplayRank();

    /**
     * If the player is disguised, this will return the display skin texture value of the disguise
     * If the player is not disguised, this will return the display skin texture value of the player
     *
     * @return The display texture value of the player
     */
    String getDisplayTextureValue();

    /**
     * If the player is disguised, this will return the display skin texture signature of the disguise
     * If the player is not disguised, this will return the display skin texture signature of the player
     *
     * @return The display skin texture signature of the player
     */
    String getDisplayTextureSignature();

    /**
     * If this profile instance is not a real profile but a fake disguised profile
     * this will return true
     *
     * @return If the profile is a fake disguised profile
     */
    boolean isDisguiseProfile();

    /**
     * The lang of the player
     *
     * @return The lang of the player
     */
    TranslatableLang getLang();

    /**
     * The lang to set
     *
     * @param lang The lang to set
     */
    void setLang(TranslatableLang lang);

    /**
     * If the player is bypassing the vpn check
     *
     * @return If the player is bypassing the vpn check
     */
    boolean isVpnBypass();

    /**
     * Sets if the player is bypassing the vpn check
     *
     * @param vpnBypass If the player is bypassing the vpn check
     */
    void setVpnBypass(boolean vpnBypass);
}
