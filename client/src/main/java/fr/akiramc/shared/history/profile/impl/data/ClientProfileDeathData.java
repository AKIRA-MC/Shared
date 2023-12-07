package fr.akiramc.shared.history.profile.impl.data;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.defaults.data.ProfileDeathData;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileDeathData implements ProfileDeathData, DataSerializable {

    @Expose
    private UUID killerUniqueId;

    @Expose
    private long deathTime = -1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(deathTime);

        if(deathTime != -1) {
            output.writeLong(killerUniqueId.getMostSignificantBits());
            output.writeLong(killerUniqueId.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        deathTime = input.readLong();

        if(deathTime != -1) {
            killerUniqueId = new UUID(input.readLong(), input.readLong());
        }
    }

    @Override
    public boolean isDead() {
        return deathTime != -1;
    }
}
