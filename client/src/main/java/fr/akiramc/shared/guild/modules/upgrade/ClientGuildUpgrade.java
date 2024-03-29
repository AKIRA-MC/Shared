package fr.akiramc.shared.guild.modules.upgrade;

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
public class ClientGuildUpgrade implements GuildUpgrade, DataSerializable {
    private int level = 0;
    private int stars = 0;
    private int points = 0;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(this.level);
        output.writeInt(this.stars);
        output.writeInt(this.points);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.level = input.readInt();
        this.stars = input.readInt();
        this.points = input.readInt();
    }

    @Override
    public int getStarsToNextLevel() {
        return 12 + (5 * this.level);
    }

    @Override
    public int getPointsToNextLevel() {
        return 4000 + (3000 * this.level);
    }
}
