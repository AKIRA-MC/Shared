package fr.akiramc.shared.profile.modules.heads;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.profile.modules.heads.HeadData;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientHeadData implements HeadData, DataSerializable {
    private int id;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(id);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = input.readInt();
    }
}
