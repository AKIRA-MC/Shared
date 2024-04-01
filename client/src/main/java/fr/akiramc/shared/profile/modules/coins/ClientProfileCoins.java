package fr.akiramc.shared.profile.modules.coins;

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
public class ClientProfileCoins implements ProfileCoins, DataSerializable {

    private int coins = 2000;
    private int multiplier = 1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(coins);
        output.writeInt(multiplier);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.coins = input.readInt();
        this.multiplier = input.readInt();
    }

    @Override
    public void addCoins(int coins, boolean multiplier) {
        if(multiplier) {
            double multiplierDecimal = 1 + (this.multiplier / 100.0);
            double newCoins = coins * multiplierDecimal;
            this.coins += (int) newCoins;
        } else {
            this.coins += coins;
        }
    }
}
