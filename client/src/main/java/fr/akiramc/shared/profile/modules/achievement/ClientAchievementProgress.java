package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Getter
@NoArgsConstructor
public class ClientAchievementProgress implements AchievementProgress, DataSerializable {
    private String achievementId;
    private List<ClientAchievementStepProgress> stepsProgress;

    public ClientAchievementProgress(String achievementId, List<ClientAchievementStepProgress> stepsProgress) {
        this.achievementId = achievementId;
        this.stepsProgress = stepsProgress;
    }

    @Override
    public List<AchievementStepProgress> getStepsProgress() {
        return Collections.unmodifiableList(stepsProgress);
    }

    @Override
    public void progressStep(String stepId, short progress) {
        this.stepsProgress.stream()
                .filter(it -> it.getStepId().equals(stepId))
                .findFirst()
                .ifPresent(it -> it.setProgress(progress));
    }

    @Override
    public boolean isCompleted() {
        return stepsProgress.stream().allMatch(AchievementStepProgress::isCompleted);
    }

    @Override
    public void writeData(ObjectDataOutput objectDataOutput) throws IOException {
        ObjectDataHelper.writeString(objectDataOutput, achievementId);
        objectDataOutput.writeInt(stepsProgress.size());
        for (ClientAchievementStepProgress stepProgress : stepsProgress) {
            stepProgress.writeData(objectDataOutput);
        }
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        ObjectDataHelper.readString(objectDataInput);
        int size = objectDataInput.readInt();
        this.stepsProgress.clear();
        for (int i = 0; i < size; i++) {
            ClientAchievementStepProgress stepProgress = new ClientAchievementStepProgress();
            stepProgress.readData(objectDataInput);
            stepsProgress.add(stepProgress);
        }
    }
}
