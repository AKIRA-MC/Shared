package fr.akiramc.shared.guild.modules.banner;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientGuildBanner implements GuildBanner, DataSerializable {

    private byte dyeColor = 15;
    private List<ClientGuildPattern> patterns = new ArrayList<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeByte(this.dyeColor);
        output.writeInt(this.patterns.size());

        for (ClientGuildPattern pattern : this.patterns) {
            output.writeByte(pattern.getDyeData());
            ObjectDataHelper.writeString(output, pattern.getPattern());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.dyeColor = input.readByte();
        int size = input.readInt();

        for (int i = 0; i < size; i++) {
            byte dyeColor = input.readByte();
            String pattern = ObjectDataHelper.readString(input);
            this.patterns.add(new ClientGuildPattern(dyeColor, pattern));
        }
    }

    @Override
    public Collection<GuildPattern> getPatterns() {
        return Collections.unmodifiableCollection(this.patterns);
    }

    @Override
    public void setPatterns(Collection<GuildPattern> patterns) {
        this.patterns.clear();
        patterns.forEach(pattern -> this.patterns.add((ClientGuildPattern) pattern));
    }

    @Override
    public void addPattern(GuildPattern pattern) {
        this.patterns.add((ClientGuildPattern) pattern);
    }

    @Override
    public void removePattern(GuildPattern pattern) {
        this.patterns.remove(pattern);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        ClientGuildBanner that = (ClientGuildBanner) object;
        return dyeColor == that.dyeColor && Objects.equals(patterns, that.patterns);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dyeColor, patterns);
    }

    @Override
    public GuildBanner clone() {
        return new ClientGuildBanner(this.dyeColor, new ArrayList<>(this.patterns));
    }
}
