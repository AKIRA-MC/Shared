package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;

import java.io.IOException;
import java.util.*;

public class ClientProfileAchievement implements ProfileAchievement, DataSerializable {
    private final Map<String, ClientAchievementProgress> achievements = new HashMap<>();

    @Override
    public void progressAchievement(String achievementId, String stepId, short progress) {
        if (!achievements.containsKey(achievementId)) {
            Set<AchievementStep> steps = API.getAchievementHandler().getAchievement(achievementId).getSteps();

            List<ClientAchievementStepProgress> stepProgresses = new ArrayList<>();
            for (AchievementStep step : steps) {
                stepProgresses.add(new ClientAchievementStepProgress(step.getId(), step.getGoal()));
            }

            achievements.put(achievementId, new ClientAchievementProgress(achievementId, stepProgresses));
        }
        achievements.get(achievementId).progressStep(stepId, progress);
    }

    @Override
    public Map<String, AchievementProgress> getAchievements() {
        return Collections.unmodifiableMap(achievements);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(this.achievements.size());
        for (ClientAchievementProgress achievementProgresses : this.achievements.values()) {
            achievementProgresses.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientAchievementProgress achievementProgress = new ClientAchievementProgress();
            achievementProgress.readData(input);
            this.achievements.put(achievementProgress.getAchievementId(), achievementProgress);
        }
    }
}
