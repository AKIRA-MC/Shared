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
    private static final int BASE_EXPERIENCE_NEEDED = 1000;

    private int level = 1;
    private int experience = 0;
    private int multiplier = 1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
        output.writeInt(multiplier);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.level = input.readInt();
        this.experience = input.readInt();
        this.multiplier = input.readInt();
    }

    @Override
    public int getExperienceNeeded() {
        return (int) (BASE_EXPERIENCE_NEEDED * Math.pow(level, 2));
    }

    @Override
    public void addExperience(int experience, boolean multiplier) {
        if(multiplier) {
            double multiplierDecimal = 1 + (this.multiplier / 100.0);
            double newCoins = experience * multiplierDecimal;
            this.experience += (int) newCoins;
        } else {
            this.experience += experience;
        }
    }
}
