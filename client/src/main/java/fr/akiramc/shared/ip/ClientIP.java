package fr.akiramc.shared.ip;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientIP implements IP, DataSerializable {
    @SerializedName("_id")
    private UUID id;

    private UUID owner;
    private String ip;
    private String isp;
    private String country;
    private String region;
    private String city;
    private String zip;
    private int asn;
    private long date;

    public ClientIP(UUID owner, String ip, String isp, String country, String region, String city, String zip, int asn) {
        this.id = UUID.randomUUID();
        this.owner = owner;
        this.ip = ip;
        this.isp = isp;
        this.country = country;
        this.region = region;
        this.city = city;
        this.zip = zip;
        this.asn = asn;
        this.date = System.currentTimeMillis();
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());
        output.writeLong(owner.getMostSignificantBits());
        output.writeLong(owner.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, ip);
        ObjectDataHelper.writeString(output, isp == null ? "$$" : isp);
        ObjectDataHelper.writeString(output, country == null ? "$$" : country);
        ObjectDataHelper.writeString(output, region == null ? "$$" : region);
        ObjectDataHelper.writeString(output, city == null ? "$$" : city);
        ObjectDataHelper.writeString(output, zip == null ? "$$" : zip);
        output.writeInt(asn);
        output.writeLong(date);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        owner = new UUID(input.readLong(), input.readLong());
        ip = ObjectDataHelper.readString(input);
        isp = ObjectDataHelper.readString(input);
        country = ObjectDataHelper.readString(input);
        region = ObjectDataHelper.readString(input);
        city = ObjectDataHelper.readString(input);
        zip = ObjectDataHelper.readString(input);
        asn = input.readInt();
        date = input.readLong();

        if (isp.equals("$$")) isp = null;
        if (country.equals("$$")) country = null;
        if (region.equals("$$")) region = null;
        if (city.equals("$$")) city = null;
        if (zip.equals("$$")) zip = null;
    }
}