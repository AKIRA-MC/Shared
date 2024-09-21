package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchAS;
import fr.akiramc.shared.match.profile.impl.ClientMatchASProfile;
import fr.akiramc.shared.match.win.impl.ClientMatchRoleWinData;

import java.util.UUID;

public class ClientMatchAS extends ClientMatchUHC<ClientMatchASProfile, ClientMatchRoleWinData> implements MatchAS<ClientMatchASProfile, ClientMatchRoleWinData>, DataSerializable {
    public ClientMatchAS() {
        this.profileClass = ClientMatchASProfile.class;
        this.winDataClass = ClientMatchRoleWinData.class;
        this.winData = new ClientMatchRoleWinData();
    }

    public ClientMatchAS(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchASProfile.class, ClientMatchRoleWinData.class);
    }
}
