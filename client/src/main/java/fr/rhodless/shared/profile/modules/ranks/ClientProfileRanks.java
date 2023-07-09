package fr.rhodless.shared.profile.modules.ranks;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.API;
import fr.rhodless.shared.profile.modules.rank.ProfileGrant;
import fr.rhodless.shared.profile.modules.rank.ProfileRanks;
import fr.rhodless.shared.rank.Rank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileRanks implements ProfileRanks, DataSerializable {
    private List<ProfileGrant> grants = new ArrayList<>();

    @Override
    public ProfileGrant getActiveGrant() {
        ProfileGrant toReturn = null;

        for (ProfileGrant grant : grants) {
            if (grant.isActive()) {
                if (toReturn == null || grant.getRank().getWeight() > toReturn.getRank().getWeight()) {
                    toReturn = grant;
                }
            }
        }

        return toReturn == null ? API.getRankHandler().getDefaultGrant() : toReturn;
    }

    @Override
    public Collection<ProfileGrant> getAllGrants() {
        return grants;
    }

    @Override
    public Collection<ProfileGrant> getActiveGrants() {
        return grants.stream().filter(ProfileGrant::isActive).collect(Collectors.toList());
    }

    @Override
    public void deleteGrant(ProfileGrant grant) {
        this.grants.remove(grant);
    }

    @Override
    public void addGrant(ProfileGrant grant) {
        this.grants.add(grant);
    }

    @Override
    public ProfileGrant getGrant(String id) {
        return grants.stream().filter(grant -> grant.getId().toString().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        writeNormalData(output);
    }

    public void writeNormalData(DataOutput output) throws IOException {
        output.writeInt(grants.size());
        for (ProfileGrant grant : grants) {
            ClientProfileGrant profileGrant = (ClientProfileGrant) grant;

            profileGrant.writeNormalData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        readNormalData(input);
    }

    public void readNormalData(DataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientProfileGrant grant = new ClientProfileGrant();
            grant.readNormalData(input);

            grants.add(grant);
        }
    }
}
