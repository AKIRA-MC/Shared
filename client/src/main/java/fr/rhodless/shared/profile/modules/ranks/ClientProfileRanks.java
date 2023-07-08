package fr.rhodless.shared.profile.modules.ranks;

import fr.rhodless.shared.profile.modules.rank.ProfileGrant;
import fr.rhodless.shared.profile.modules.rank.ProfileRanks;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileRanks implements ProfileRanks {
    private List<ClientProfileGrant> grants = new ArrayList<>();

    @Override
    public ProfileGrant getActiveGrant() {
        // todo sort power

        return null;
    }

    @Override
    public Collection<ProfileGrant> getActiveGrants() {
        return grants.stream().filter(ClientProfileGrant::isActive).collect(Collectors.toList());
    }

    @Override
    public void deleteGrant(ProfileGrant grant) {
        this.grants.remove((ClientProfileGrant) grant);
    }

    @Override
    public void addGrant(ProfileGrant grant) {
        this.grants.add((ClientProfileGrant) grant);
    }
}
