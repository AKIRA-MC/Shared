package fr.akiramc.shared.antivpn;

public enum IPType {
    NORMAL("Normal"),
    DATA_CENTER("Data Center"),
    PUBLIC_PROXY("Public Proxy"),
    TOR_RELAY("Tor Exit Relay"),
    ;


    public String displayName;

    IPType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean is() {
        return this != NORMAL;
    }
}
