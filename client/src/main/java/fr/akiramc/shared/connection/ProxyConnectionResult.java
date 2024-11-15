package fr.akiramc.shared.connection;

import com.google.gson.JsonObject;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@Getter
@RequiredArgsConstructor
public class ProxyConnectionResult implements ConnectionResult {
    private final String status;
    private final String ip;
    private final boolean proxy;

    public ProxyConnectionResult(JsonObject object) {
        this.status = object.get("status").getAsString();
        String ipKey = object.entrySet().stream()
                .filter(entry -> entry.getKey().matches("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b"))
                .findFirst()
                .map(Map.Entry::getKey)
                .orElse(null);

        if (ipKey != null) {
            this.ip = ipKey;
            JsonObject ipDetails = object.getAsJsonObject(ipKey);
            this.proxy = ipDetails.get("proxy").getAsString().equals("yes");
        } else {
            throw new IllegalArgumentException("IP details are missing in the JSON");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ProxyConnectionResult that = (ProxyConnectionResult) o;

        return ip.equals(that.ip);
    }

    @Override
    public int hashCode() {
        return ip.hashCode();
    }
}
