package fr.akiramc.shared.profile.modules.blacklist;

import java.util.Collection;
import java.util.UUID;

public interface ProfileBlacklists {

    Collection<ProfileBlacklist> getBlacklistedPlayers();

    void addBlacklist(ProfileBlacklist profileBlacklist);

    void deleteBlacklist(ProfileBlacklist profileBlacklist);

    ProfileBlacklist getBlacklist(UUID uniqueId);

}
