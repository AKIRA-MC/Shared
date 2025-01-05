package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchJJK;
import fr.akiramc.shared.match.profile.impl.ClientMatchJJKProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchJJK extends ClientMatchUHC<ClientMatchJJKProfile, ClientMatchWinData> implements MatchJJK<ClientMatchJJKProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchJJK() {
        this.profileClass = ClientMatchJJKProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchJJK(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchJJKProfile.class, ClientMatchWinData.class);
    }
}
