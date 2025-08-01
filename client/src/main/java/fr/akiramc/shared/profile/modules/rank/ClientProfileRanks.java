package fr.akiramc.shared.profile.modules.rank;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.PracticeServerData;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileRanks implements ProfileRanks, DataSerializable {
    private List<ClientProfileGrant> grants = new ArrayList<>();

    @Override
    public boolean isValidOnCurrentServer(ProfileGrant grant) {
        if (!grant.isActive()) {
            return false;
        }

        ServerData currentServerData = API.getServerHandler().getCurrentFirstServerData();
        if (currentServerData == null) {
            return true;
        }

        int weight = grant.getRank().getWeight();
        if (weight == 1 || weight == 4 || weight == 8) {
            return !(currentServerData instanceof PracticeServerData);
        }

        if (weight == 7 || weight == 2) {
            return currentServerData instanceof PracticeServerData;
        }

        return true;
    }

    @Override
    public ProfileGrant getActiveGrant() {
        ProfileGrant toReturn = null;

        for (ProfileGrant grant : grants) {
            if (grant.isActive() && !grant.getRank().isInvisible() && isValidOnCurrentServer(grant)) {
                if (toReturn == null || grant.getRank().getWeight() > toReturn.getRank().getWeight()) {
                    toReturn = grant;
                }
            }
        }

        return toReturn == null ? API.getRankHandler().getDefaultGrant() : toReturn;
    }

    @Override
    public Collection<ProfileGrant> getAllGrants() {
        return Collections.unmodifiableList(grants);
    }

    @Override
    public Collection<ProfileGrant> getActiveGrants() {
        List<ProfileGrant> list = new ArrayList<>();
        for (ClientProfileGrant grant : grants) {
            if (grant.isActive() && isValidOnCurrentServer(grant)) {
                list.add(grant);
            }
        }

        return list;
    }

    @Override
    public void deleteGrant(ProfileGrant grant) {
        this.grants.remove((ClientProfileGrant) grant);
    }

    @Override
    public void addGrant(ProfileGrant grant) {
        this.grants.add((ClientProfileGrant) grant);
    }

    @Override
    public ProfileGrant getGrant(String id) {
        for (ClientProfileGrant grant : grants) {
            if (grant.getId().toString().equals(id)) {
                return grant;
            }
        }

        return null;
    }

    @Override
    public boolean hasPermission(int weight) {
        for (ProfileGrant activeGrant : this.getActiveGrants()) {
            if (activeGrant.getRank().getWeight() >= weight) {
                return true;
            }
        }

        return weight == 0;
    }

    @Override
    public boolean isModerator() {
        for (ProfileGrant activeGrant : this.getActiveGrants()) {
            if (activeGrant.getRank().isModerator()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean hasUnlimitedHosts() {
        for (ProfileGrant activeGrant : this.getActiveGrants()) {
            if (activeGrant.getRank().isUnlimitedHosts()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String getColor() {
        return this.getActiveGrant().getRank().getPrefix().substring(0, 2);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(grants.size());
        for (ClientProfileGrant grant : grants) {
            grant.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.grants.clear();

        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientProfileGrant grant = new ClientProfileGrant();
            grant.readData(input);

            grants.add(grant);
        }
    }
}
