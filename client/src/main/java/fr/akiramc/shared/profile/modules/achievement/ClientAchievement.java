package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientAchievement implements Achievement, DataSerializable {
    private short id;
    private int goal;
    private int progress;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeShort(id);
        output.writeInt(goal);
        output.writeInt(progress);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = input.readShort();
        goal = input.readInt();
        progress = input.readInt();
    }

    @Override
    public boolean isCompleted() {
        return progress >= goal;
    }
}
