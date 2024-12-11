package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.*;

public class ClientProfileAchievement implements ProfileAchievement, DataSerializable {
    private final Map<Short, ClientAchievement> achievements = new HashMap<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(this.achievements.size());
        for (ClientAchievement achievement : this.achievements.values()) {
            achievement.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.achievements.clear();
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientAchievement achievement = new ClientAchievement();
            achievement.readData(input);
            this.achievements.put(achievement.getId(), achievement);
        }
    }

    @Override
    public void addAchievement(Achievement achievement) {
        this.achievements.put(achievement.getId(), (ClientAchievement) achievement);
    }

    @Override
    public void removeAchievement(Achievement achievement) {
        this.achievements.remove(achievement.getId());
    }

    @Override
    public Achievement createAchievement(AchievementType achievementType) {
        return new ClientAchievement(achievementType.getId(), achievementType.getGoal(), 0);
    }

    @Override
    public Achievement createAchievement(short id, int goal) {
        return new ClientAchievement(id, goal, 0);
    }

    @Override
    public Achievement getAchievement(short id) {
        return this.achievements.get(id);
    }

    @Override
    public Achievement getAchievement(AchievementType achievementType) {
        return this.achievements.get(achievementType.getId());
    }

    @Override
    public Collection<Achievement> getAchievements() {
        return Collections.unmodifiableCollection(this.achievements.values());
    }
}
