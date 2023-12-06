package fr.akiramc.shared.history.profile.impl;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.ClientHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.UHCHistoryProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientUHCHistoryProfile extends ClientHistoryProfile implements UHCHistoryProfile, DataSerializable {

    @Expose
    @SerializedName("_id")
    private UUID uniqueId;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
    }
}
