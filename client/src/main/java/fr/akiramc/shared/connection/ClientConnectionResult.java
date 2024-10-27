package fr.akiramc.shared.connection;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ClientConnectionResult implements ConnectionResult {
    private final String ip;
    private final String country;
    private final int asn;
    private final String org;
    @SerializedName("ipType")
    private final AddressType addressType;

    public ClientConnectionResult(JsonObject object) {
        this.ip = object.get("ip").getAsString();
        this.country = object.get("country_name").getAsString();
        this.asn = object.get("autonomous_system_number").getAsInt();
        this.org = object.get("autonomous_system_organization").getAsString();
        this.addressType = getFromRequest(object);
    }

    @Override
    public boolean isVPN() {
        return addressType.is();
    }

    private AddressType getFromRequest(JsonObject object) {
        if (object.get("data_center").getAsBoolean()) {
            return AddressType.DATA_CENTER;
        }
        if (object.get("public_proxy").getAsBoolean()) {
            return AddressType.PUBLIC_PROXY;
        }
        if (object.get("tor_exit_relay").getAsBoolean()) {
            return AddressType.TOR_RELAY;
        }
        return AddressType.NORMAL;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientConnectionResult that = (ClientConnectionResult) o;

        return ip.equals(that.ip);
    }

    @Override
    public int hashCode() {
        return ip.hashCode();
    }
}
