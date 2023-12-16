package fr.akiramc.shared.profile.modules.rank;

import java.util.Collection;

public interface ProfileRanks {
    Collection<ProfileGrant> getAllGrants();

    ProfileGrant getActiveGrant();

    Collection<ProfileGrant> getActiveGrants();

    void deleteGrant(ProfileGrant grant);

    void addGrant(ProfileGrant grant);

    ProfileGrant getGrant(String id);

    boolean hasPermission(int weight);

    boolean isModerator();

    boolean hasUnlimitedHosts();

    String getColor();
}
