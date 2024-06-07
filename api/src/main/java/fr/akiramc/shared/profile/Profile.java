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
import java.util.function.Consumer;

public interface Profile {
    /**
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
     * @return The settings of the player
     */
    ProfileSettings getSettings();

    /**
     * @return The ranks of the player
     */
    ProfileRanks getRanks();

    /**
     * @return The friends of the player
     */
    ProfileFriends getFriends();

    /**
     * @return The blocks of the player
     */
    ProfileBlocks getBlocks();

    /**
     * @return The alts of the player
     */
    ProfileAlts getAlts();

    /**
     * @return The two factor authentication of the player
     */
    Profile2fa getTwoFactor();

    /**
     * @return The blacklists of the player
     */
    ProfileBlacklists getBlacklists();

    /**
     * @return The history of the player
     */
    ProfileHistory getHistory();

    /**
     * @return The inventory of the player
     */
    ProfileInventory getInventory();

    /**
     * @return The heads of the player
     */
    ProfileHeads getHeads();

    /**
     * @return The staff of the player
     */
    ProfileStaff getStaff();

    /**
     * @return The prestige of the player
     */
    ProfilePrestige getPrestige();

    /**
     * @return The coins of the player
     */
    ProfileCoins getCoins();

    /**
     * @return The current disguise of the player (not null even if the player is not disguised)
     */
    ProfileDisguise getDisguise();

    /**
     * @return The last time the player was seen
     */
    long getLastSeen();

    /**
     * @param lastSeen The last seen to set
     */
    void setLastSeen(long lastSeen);

    /**
     * @return The first time the player was seen
     */
    long getFirstSeen();

    /**
     * @param firstSeen The first seen to set
     */
    void setFirstSeen(long firstSeen);

    /**
     * @return The play time of the player
     */
    long getPlayTime();

    /**
     * @param playTime The play time to set
     */
    void setPlayTime(long playTime);

    /**
     * @return The total hosts of the player
     */
    int getHosts();

    /**
     * @param hosts The total hosts to set
     */
    void setHosts(int hosts);

    /**
     * @return The all-stars hosts of the player
     */
    int getAsHosts();

    /**
     * @param asHosts The all-stars hosts to set
     */
    void setAsHosts(int asHosts);

    /**
     * @return The guild id of the player (may be null)
     */
    UUID getGuildId();

    /**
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
     * @param discordId The discord id to set
     */
    void setDiscordId(String discordId);

    /**
     * @param ip The (non-hashed) ip to add
     */
    void setCurrentIP(String ip);

    /**
     * @param ip The (non-hashed) ip to add
     * @return If the ip was added and if it the alts should be checked
     */
    boolean setNewIp(String ip);

    /**
     * @return The last time the profile created a server
     */
    long getCreatedHostTime();

    /**
     * @param createdHostTime The last time the profile created a server
     */
    void setCreatedHostTime(long createdHostTime);

    /**
     * @return The skin texture value of the player
     */
    String getTextureValue();

    /**
     * @param texture The texture value to set
     */
    void setTextureValue(String texture);

    /**
     * @return The skin texture signature of the player
     */
    String getTextureSignature();

    /**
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
     * @return The lang of the player
     */
    TranslatableLang getLang();

    /**
     * @param lang The lang to set
     */
    void setLang(TranslatableLang lang);
}
