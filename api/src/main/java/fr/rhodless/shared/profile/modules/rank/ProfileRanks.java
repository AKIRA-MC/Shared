package fr.rhodless.shared.profile.modules.rank;

import java.util.Collection;
import java.util.Set;

public interface ProfileRanks {
    Collection<ProfileGrant> getGrants();

    ProfileGrant getActiveGrant();

    Collection<ProfileGrant> getActiveGrants();

    void deleteGrant(ProfileGrant grant);

    void addGrant(ProfileGrant grant);

    ProfileGrant getGrant(String id);
}
