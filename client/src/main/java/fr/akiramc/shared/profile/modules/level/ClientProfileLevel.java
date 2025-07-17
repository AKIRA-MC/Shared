package fr.akiramc.shared.profile.modules.level;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.util.chat.SharedColor;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
public class ClientProfileLevel implements ProfileLevel, DataSerializable {

    private int level;
    private int experience;
    private int experienceNeeded;
    private int prestigeLevel;
    private PrestigeType prestigeType;
    private SharedColor prestigeColor;

    public ClientProfileLevel() {
        this.level = 1;
        this.experience = 0;
        this.experienceNeeded = getExperienceNeeded(level + 1);
        this.prestigeLevel = 0;
        this.prestigeType = PrestigeType.NONE;
        this.prestigeColor = prestigeType.getColor();
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(level);
        output.writeInt(experience);
        output.writeInt(experienceNeeded);
        output.writeInt(prestigeLevel);
        output.writeInt(prestigeType.ordinal());
        output.writeChar(prestigeColor.getCode());
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        level = input.readInt();
        experience = input.readInt();
        experienceNeeded = input.readInt();
        prestigeLevel = input.readInt();
        prestigeType = PrestigeType.values()[input.readInt()];
        prestigeColor = SharedColor.getByChar(input.readChar());
    }

    @Override
    public void addExperience(int experience) {
        int newExperience = this.experience + experience;

        while (newExperience >= experienceNeeded && level < getMaxLevel(prestigeLevel)) {
            newExperience -= experienceNeeded;
            level++;

            experienceNeeded = getExperienceNeeded(level + 1);
        }

        this.experience = newExperience;
    }

    @Override
    public int getExperienceNeeded(int level) {
        if (prestigeLevel >= 10) {
            return (int) Math.round(0.75 * level + 0.00085 * Math.pow(level, 2));
        }

        return (int) Math.round((4 * level + 1) * Math.pow(level, 2));
    }

    @Override
    public int getMaxLevel(int prestigeLevel) {
        if (prestigeLevel >= 10) {
            return 1000;
        }

        return 50;
    }

    @Override
    public int getMaxLevel() {
        return getMaxLevel(prestigeLevel);
    }
}
