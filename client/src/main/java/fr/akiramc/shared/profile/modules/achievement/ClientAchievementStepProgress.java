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

@Getter
@NoArgsConstructor
public class ClientAchievementStepProgress implements AchievementStepProgress, DataSerializable {
    private String stepId;
    private short goal;
    @Setter private short progress;

    public ClientAchievementStepProgress(String stepId, short goal) {
        this.stepId = stepId;
        this.goal = goal;
        this.progress = 0;
    }

    @Override
    public void writeData(ObjectDataOutput objectDataOutput) throws IOException {
        objectDataOutput.writeShort(progress);
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        progress = objectDataInput.readShort();
    }

    @Override
    public boolean isCompleted() {
        return progress >= goal;
    }
}
