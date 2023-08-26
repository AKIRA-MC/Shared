package fr.akiramc.shared.antivpn;

import java.util.UUID;
import java.util.function.Consumer;

public interface AntiVPNHandler {
    void checkIp(UUID player, String ip, Consumer<VPNResult> consumer);

    boolean isWhitelisted(String ip);

    void addWhitelist(String ip);

    void removeWhitelist(String ip);

    boolean isWhitelistedPlayer(UUID player);

    void addWhitelistPlayer(UUID player);

    void removeWhitelistPlayer(UUID player);
}
