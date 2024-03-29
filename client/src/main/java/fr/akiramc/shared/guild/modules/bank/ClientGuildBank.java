package fr.akiramc.shared.guild.modules.bank;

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
public class ClientGuildBank implements GuildBank, DataSerializable {
    private int upgrade = 1;
    private int coins = 0;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(this.upgrade);
        output.writeInt(this.coins);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.upgrade = input.readInt();
        this.coins = input.readInt();
    }

    @Override
    public int getMaxCoins() {
        return this.upgrade * 2000;
    }
}
