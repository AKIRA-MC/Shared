package fr.akiramc.shared.guild.modules.member.prestige;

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
public class ClientGuildPrestige implements GuildPrestige, DataSerializable {
    private int prestigeExperience = 0;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(prestigeExperience);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        prestigeExperience = input.readInt();
    }

    @Override
    public void addPrestigeExperience(int prestigeExperience) {
        this.prestigeExperience += prestigeExperience;
    }

    @Override
    public void removePrestigeExperience(int prestigeExperience) {
        this.prestigeExperience -= prestigeExperience;
    }

    @Override
    public PrestigeType getPrestigeType() {
        return PrestigeType.getFromExperience(prestigeExperience);
    }
}
