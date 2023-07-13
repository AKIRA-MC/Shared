package fr.rhodless.shared.profile;

import fr.rhodless.shared.profile.modules.friend.ProfileFriends;
import fr.rhodless.shared.profile.modules.rank.ProfileRanks;
import fr.rhodless.shared.profile.modules.settings.ProfileSettings;

import java.util.UUID;

public interface Profile {
    UUID getUniqueId();

    String getName();

    void setName(String name);

    ProfileSettings getSettings();

    ProfileRanks getRanks();

    ProfileFriends getFriends();

    long getLastSeen();

    void setLastSeen(long lastSeen);

    long getFirstSeen();

    void setFirstSeen(long firstSeen);

    long getPlayTime();

    void setPlayTime(long playTime);

    int getCoins();

    void setCoins(int hosts);

    int getHosts();

    void setHosts(int hosts);
}
