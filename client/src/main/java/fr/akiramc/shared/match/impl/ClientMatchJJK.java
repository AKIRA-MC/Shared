package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchJJK;
import fr.akiramc.shared.match.profile.impl.ClientMatchJJKProfile;
import fr.akiramc.shared.match.win.impl.ClientMatchRoleWinData;

import java.util.UUID;

public class ClientMatchJJK extends ClientMatchUHC<ClientMatchJJKProfile, ClientMatchRoleWinData> implements MatchJJK<ClientMatchJJKProfile, ClientMatchRoleWinData>, DataSerializable {
    public ClientMatchJJK() {
        this.profileClass = ClientMatchJJKProfile.class;
        this.winDataClass = ClientMatchRoleWinData.class;
        this.winData = new ClientMatchRoleWinData();
    }

    public ClientMatchJJK(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchJJKProfile.class, ClientMatchRoleWinData.class);
    }
}
