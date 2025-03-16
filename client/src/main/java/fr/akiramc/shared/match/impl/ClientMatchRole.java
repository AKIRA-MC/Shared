package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchRole;
import fr.akiramc.shared.match.profile.impl.ClientMatchRoleProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchRole extends ClientMatchUHC<ClientMatchRoleProfile, ClientMatchWinData> implements MatchRole<ClientMatchRoleProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchRole() {
        this.profileClass = ClientMatchRoleProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchRole(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchRoleProfile.class, ClientMatchWinData.class);
    }
}
