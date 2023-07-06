package fr.rhodless.shared.profile;

import fr.rhodless.shared.profile.settings.ProfileSettings;

import java.util.UUID;

public interface Profile {
    UUID getUniqueId();

    String getName();

    void setName(String name);

    ProfileSettings getSettings();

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
