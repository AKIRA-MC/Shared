package fr.akiramc.shared.profile.modules.prestige;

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
@AllArgsConstructor
@NoArgsConstructor
public class ClientProfilePrestige implements ProfilePrestige, DataSerializable {
    private static final int BASE_EXPERIENCE_NEEDED = 100;

    private int level = 1;
    private int experience = 0;
    private int multiplier = 1;
    private int experienceNeeded = calculateExperienceNeeded(1);

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
        output.writeInt(multiplier);
        output.writeInt(experienceNeeded);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.level = input.readInt();
        this.experience = input.readInt();
        this.multiplier = input.readInt();
        this.experienceNeeded = input.readInt();
    }

    @Override
    public void setLevel(int level) {
        this.level = level;
        this.experienceNeeded = calculateExperienceNeeded(level);
    }

    @Override
    public void addExperience(int experience, boolean multiplier) {
        this.experience += multiplier ? experience * this.multiplier : experience;
    }

    private int calculateExperienceNeeded(int level) {
        if (level >= 50) {
            return 600;
        }

        return BASE_EXPERIENCE_NEEDED + (level * 10);
    }
}
