package fr.akiramc.shared.guild.modules.slot;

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
@NoArgsConstructor
@AllArgsConstructor
public class ClientGuildSlot implements GuildSlot, DataSerializable {
    private int upgrade = 1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(this.upgrade);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.upgrade = input.readInt();
    }

    @Override
    public int getSlot() {
        return upgrade * 2;
    }

    @Override
    public int getPointsToNextSlot() {
        return upgrade * 1000;
    }

    @Override
    public int getStarsToNextSlot() {
        return upgrade + 1;
    }
}
