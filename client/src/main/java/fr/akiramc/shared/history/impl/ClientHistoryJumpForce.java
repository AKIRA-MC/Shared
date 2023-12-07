package fr.akiramc.shared.history.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryJumpForce;

import java.io.IOException;

public class ClientHistoryJumpForce extends ClientHistoryMG implements HistoryJumpForce, DataSerializable {

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);
    }
}
