package fr.akiramc.shared.profile.practice.hazelcast;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.StreamSerializer;
import fr.akiramc.shared.profile.practice.WrapperProfileData;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

public class WrapperProfileDataSerializer implements StreamSerializer<WrapperProfileData> {
    @Override
    public void write(@NotNull ObjectDataOutput objectDataOutput, @NotNull WrapperProfileData wrapperProfileData) throws IOException {
        wrapperProfileData.writeData(objectDataOutput);
    }

    @Override
    public @NotNull WrapperProfileData read(@NotNull ObjectDataInput objectDataInput) throws IOException {
        WrapperProfileData wrapperProfileData = new WrapperProfileData();
        wrapperProfileData.readData(objectDataInput);
        return wrapperProfileData;
    }

    @Override
    public int getTypeId() {
        return 1000;
    }
}
