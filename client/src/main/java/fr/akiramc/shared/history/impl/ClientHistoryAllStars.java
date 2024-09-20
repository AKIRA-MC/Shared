package fr.akiramc.shared.history.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryAllStars;
import fr.akiramc.shared.history.profile.impl.ClientHistoryAllStarsProfile;
import fr.akiramc.shared.history.win.impl.ClientHistoryRoleWinData;

import java.util.UUID;

public class ClientHistoryAllStars extends ClientHistoryUHC<ClientHistoryAllStarsProfile, ClientHistoryRoleWinData> implements HistoryAllStars<ClientHistoryAllStarsProfile, ClientHistoryRoleWinData>, DataSerializable {
    public ClientHistoryAllStars() {
        this.profileClass = ClientHistoryAllStarsProfile.class;
        this.winDataClass = ClientHistoryRoleWinData.class;
    }

    public ClientHistoryAllStars(UUID hostUniqueId) {
        super(hostUniqueId, ClientHistoryAllStarsProfile.class, ClientHistoryRoleWinData.class);
    }
}
