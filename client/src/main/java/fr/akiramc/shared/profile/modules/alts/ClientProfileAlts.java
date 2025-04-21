package fr.akiramc.shared.profile.modules.alts;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.modules.alts.protocol.ProfileAltAddPacket;
import fr.akiramc.shared.profile.modules.alts.protocol.ProfileAltRemovePacket;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;

import java.io.IOException;
import java.util.*;

@Getter
public class ClientProfileAlts implements ProfileAlts, DataSerializable {

    private final List<ClientAlt> alts = new ArrayList<>();

    @Override
    public boolean isAlt(UUID alt) {
        for (Alt it : alts) {
            if (it.getUniqueId().equals(alt)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void addAlt(Alt alt) {
        if (alts.stream().noneMatch(it -> it.getUniqueId().equals(alt.getUniqueId()))) {
            alts.add((ClientAlt) alt);
        }
    }

    @Override
    public void removeAlt(UUID alt) {
        alts.removeIf(it -> it.getUniqueId().equals(alt));
    }

    @Override
    public Collection<Alt> getMatchingAlts(String ip) {
        List<Alt> matchingAlts = new ArrayList<>();

        for (Alt it : alts) {
            if (it.getMatchedIp().equals(ip)) {
                matchingAlts.add(it);
            }
        }

        return matchingAlts;
    }

    @Override
    public void refresh() {
        List<ClientAlt> temp = new ArrayList<>();
        for (ClientAlt alt : alts) {
            if (temp.stream().noneMatch(it -> it.getUniqueId().equals(alt.getUniqueId()))) {
                temp.add(alt);
            }
        }

        this.alts.clear();
        this.alts.addAll(temp);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(alts.size());
        for (ClientAlt alt : alts) {
            alt.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientAlt clientAlt = new ClientAlt();
            clientAlt.readData(input);
            alts.add(clientAlt);
        }
    }

    @Override
    public Collection<Alt> getAlts() {
        return Collections.unmodifiableCollection(alts);
    }
}
