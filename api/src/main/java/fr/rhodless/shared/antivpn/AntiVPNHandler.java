package fr.rhodless.shared.antivpn;

import java.util.function.Consumer;

public interface AntiVPNHandler {

    void checkIp(String ip, Consumer<VPNResult> consumer);

    boolean isWhitelisted(String ip);

    void addWhitelist(String ip);

    void removeWhitelist(String ip);

}
