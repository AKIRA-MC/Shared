package fr.akiramc.shared.history.impl;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryJJK;
import fr.akiramc.shared.history.profile.impl.ClientHistoryJJKProfile;
import fr.akiramc.shared.history.win.impl.ClientHistoryRoleWinData;

import java.util.UUID;

public class ClientHistoryJJK extends ClientHistoryUHC<ClientHistoryJJKProfile, ClientHistoryRoleWinData> implements HistoryJJK<ClientHistoryJJKProfile, ClientHistoryRoleWinData>, DataSerializable {
    public ClientHistoryJJK() {
        this.profileClass = ClientHistoryJJKProfile.class;
        this.winDataClass = ClientHistoryRoleWinData.class;
    }

    public ClientHistoryJJK(UUID hostUniqueId) {
        super(hostUniqueId, ClientHistoryJJKProfile.class, ClientHistoryRoleWinData.class);
    }
}
