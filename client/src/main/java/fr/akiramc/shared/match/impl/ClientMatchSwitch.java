package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.defaults.MatchSwitch;
import fr.akiramc.shared.match.defaults.MatchTaupeGun;
import fr.akiramc.shared.match.profile.impl.ClientMatchUHCProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;

import java.util.UUID;

public class ClientMatchSwitch extends ClientMatchUHC<ClientMatchUHCProfile, ClientMatchWinData> implements MatchSwitch<ClientMatchUHCProfile, ClientMatchWinData>, DataSerializable {
    public ClientMatchSwitch() {
        this.profileClass = ClientMatchUHCProfile.class;
        this.winDataClass = ClientMatchWinData.class;
        this.winData = new ClientMatchWinData();
    }

    public ClientMatchSwitch(UUID hostUniqueId) {
        super(hostUniqueId, ClientMatchUHCProfile.class, ClientMatchWinData.class);
    }
}
