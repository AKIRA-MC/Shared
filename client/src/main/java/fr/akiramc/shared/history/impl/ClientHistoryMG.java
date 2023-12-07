package fr.akiramc.shared.history.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.defaults.HistoryJumpForce;
import fr.akiramc.shared.history.defaults.HistoryMG;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;

@Getter
@Setter
@NoArgsConstructor
public class ClientHistoryMG extends ClientHistory implements HistoryMG, DataSerializable {

    @Expose
    private long startTime = -1;

    @Expose
    private long endTime = -1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(startTime);
        output.writeLong(endTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        startTime = input.readLong();
        endTime = input.readLong();
    }

    @Override
    public long getDuration() {
        return endTime - startTime;
    }
}
