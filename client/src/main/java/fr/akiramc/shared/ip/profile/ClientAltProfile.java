package fr.akiramc.shared.ip.profile;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.ip.ClientIP;
import fr.akiramc.shared.ip.IP;
import fr.akiramc.shared.ip.alt.Alt;
import fr.akiramc.shared.ip.alt.ClientAlt;
import lombok.*;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientAltProfile implements AltProfile, DataSerializable {
    @SerializedName("_id")
    private UUID uniqueId;
    private List<ClientAlt> alts = new ArrayList<>();
    private ClientIP lastIp;
    private List<ClientIP> ips = new ArrayList<>();
    private boolean unlocked = false;

    public ClientAltProfile(UUID uniqueId, ClientIP lastIp) {
        this.uniqueId = uniqueId;
        this.lastIp = lastIp;
    }

    @Override
    public Collection<Alt> getAlts() {
        return Collections.unmodifiableCollection(alts);
    }

    @Override
    public void addAlt(Alt alt) {
        alts.add((ClientAlt) alt);
    }

    @Override
    public boolean containsAlt(UUID targetId) {
        return alts.stream().anyMatch(alt -> alt.getTargetId().equals(targetId));
    }

    @Override
    public void setLastIp(IP lastIp) {
        this.lastIp = (ClientIP) lastIp;
    }

    @Override
    public Collection<IP> getIps() {
        return Collections.unmodifiableCollection(ips);
    }

    @Override
    public void addIp(IP ip) {
        ips.add((ClientIP) ip);
    }

    @Override
    public boolean containsIp(String hashedIp) {
        return ips.stream().anyMatch(ip -> ip.getIp().equals(hashedIp));
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        output.writeInt(alts.size());
        for (ClientAlt alt : alts) {
            alt.writeData(output);
        }

        ClientIP lastIp = this.lastIp;
        lastIp.writeData(output);

        output.writeInt(ips.size());
        for (ClientIP ip : ips) {
            ip.writeData(output);
        }

        output.writeBoolean(unlocked);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        int altCount = input.readInt();
        alts = new ArrayList<>(altCount);
        for (int i = 0; i < altCount; i++) {
            ClientAlt alt = new ClientAlt();
            alt.readData(input);
            alts.add(alt);
        }

        lastIp = new ClientIP();
        lastIp.readData(input);

        int ipCount = input.readInt();
        ips = new ArrayList<>(ipCount);
        for (int i = 0; i < ipCount; i++) {
            ClientIP ip = new ClientIP();
            ip.readData(input);
            ips.add(ip);
        }

        unlocked = input.readBoolean();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ClientAltProfile clientAltProfile)) {
            return false;
        }

        return clientAltProfile.uniqueId.equals(this.uniqueId);
    }
}
