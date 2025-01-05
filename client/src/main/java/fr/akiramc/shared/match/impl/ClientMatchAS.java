package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchAS;
import fr.akiramc.shared.match.profile.impl.ClientMatchASProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchAS extends ClientMatchUHC<ClientMatchASProfile, ClientMatchWinData> implements MatchAS<ClientMatchASProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchAS() {
        this.profileClass = ClientMatchASProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchAS(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchASProfile.class, ClientMatchWinData.class);
    }
}
