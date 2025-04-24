package fr.akiramc.shared.profile.modules.level;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;

@Getter
@Setter
public class ClientProfileLevel implements ProfileLevel, DataSerializable {

    private int level;
    private int experience;
    private int experienceNeeded;

    public ClientProfileLevel() {
        this.level = 1;
        this.experience = 0;
        this.experienceNeeded = updateExperienceNeeded(level);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
        output.writeInt(experienceNeeded);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        level = input.readInt();
        experience = input.readInt();
        experienceNeeded = input.readInt();
    }

    @Override
    public int updateExperienceNeeded(int level) {
        return (int) Math.round(0.00090000 * level * level + 48.25 * level + 51.30);
    }
}
