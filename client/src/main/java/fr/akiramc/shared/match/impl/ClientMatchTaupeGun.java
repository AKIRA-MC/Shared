package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchClassic;
import fr.akiramc.shared.match.defaults.MatchTaupeGun;
import fr.akiramc.shared.match.profile.impl.ClientMatchUHCProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchTaupeGun extends ClientMatchUHC<ClientMatchUHCProfile, ClientMatchWinData> implements MatchTaupeGun<ClientMatchUHCProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchTaupeGun() {
        this.profileClass = ClientMatchUHCProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchTaupeGun(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchUHCProfile.class, ClientMatchWinData.class);
    }
}
