package fr.rhodless.shared.antivpn;

public interface VPNResult {

    boolean isVPN();

    String getIp();

    String getCountry();

    int getAsn();

    String getOrg();

    IPType getIpType();
}
