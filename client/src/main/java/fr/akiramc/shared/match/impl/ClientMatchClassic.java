package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchClassic;
import fr.akiramc.shared.match.defaults.MatchUHC;
import fr.akiramc.shared.match.profile.impl.ClientMatchUHCProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchClassic extends ClientMatchUHC<ClientMatchUHCProfile, ClientMatchWinData> implements MatchClassic<ClientMatchUHCProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchClassic() {
        this.profileClass = ClientMatchUHCProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchClassic(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchUHCProfile.class, ClientMatchWinData.class);
    }
}
