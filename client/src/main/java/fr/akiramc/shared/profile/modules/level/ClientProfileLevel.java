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
    private int prestigeLevel;
    private PrestigeType prestigeType;

    public ClientProfileLevel() {
        this.level = 1;
        this.experience = 0;
        this.experienceNeeded = updateExperienceNeeded(level + 1);
        this.prestigeLevel = 0;
        this.prestigeType = PrestigeType.NONE;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
        output.writeInt(experienceNeeded);
        output.writeInt(prestigeLevel);
        output.writeInt(prestigeType.ordinal());
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        level = input.readInt();
        experience = input.readInt();
        experienceNeeded = input.readInt();
        prestigeLevel = input.readInt();
        prestigeType = PrestigeType.values()[input.readInt()];
    }

    @Override
    public int updateExperienceNeeded(int level) {
        if (prestigeLevel >= 10) {
            return (int) Math.round(0.75 * level + 0.00085 * Math.pow(level, 2));
        }

        return (int) Math.round((4 * level + 1) * Math.pow(level, 2));
    }

    @Override
    public int getMaxLevel() {
        if (prestigeLevel >= 10) {
            return 1000;
        }

        return 50;
    }
}
