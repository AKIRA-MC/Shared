package fr.akiramc.shared.guild.modules.data;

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
public class ClientGuildData implements GuildData, DataSerializable {

    private static final int BASE_EXPERIENCE = 1000;

    private int level = 1;
    private int experience = 0;


    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        level = input.readInt();
        experience = input.readInt();
    }

    @Override
    public void addLevel(int level) {
        this.level += level;
    }

    @Override
    public void removeLevel(int level) {
        this.level -= level;
    }

    @Override
    public void addExperience(int experience) {
        this.experience += experience;
    }

    @Override
    public void removeExperience(int experience) {
        this.experience -= experience;
    }

    @Override
    public int getExperienceNeeded() {
        return (int) (BASE_EXPERIENCE * Math.pow(level, 2));
    }
}
