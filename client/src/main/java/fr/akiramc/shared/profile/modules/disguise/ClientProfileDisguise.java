package fr.akiramc.shared.profile.modules.disguise;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
public class ClientProfileDisguise implements ProfileDisguise, DataSerializable {
    private boolean disguised = false;
    private boolean disguiseOnUpdate = false;
    private String name = "";
    private UUID uniqueId = new UUID(0, 0);
    private String textureValue = "";
    private String textureSignature = "";

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeBoolean(disguised);
        output.writeBoolean(disguiseOnUpdate);
        ObjectDataHelper.writeString(output, name);
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, textureValue);
        ObjectDataHelper.writeString(output, textureSignature);
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        disguised = objectDataInput.readBoolean();
        disguiseOnUpdate = objectDataInput.readBoolean();
        name = ObjectDataHelper.readString(objectDataInput);
        uniqueId = new UUID(objectDataInput.readLong(), objectDataInput.readLong());
        textureValue = ObjectDataHelper.readString(objectDataInput);
        textureSignature = ObjectDataHelper.readString(objectDataInput);
    }
}
