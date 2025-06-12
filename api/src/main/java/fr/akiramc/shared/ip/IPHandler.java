package fr.akiramc.shared.ip;

import fr.akiramc.shared.ip.profile.AltProfile;

import java.util.UUID;
import java.util.function.Consumer;

public interface IPHandler {

    String getIPHash(String rawIp);

    AltProfile getAltProfile(UUID uniqueId);

    AltProfile createAltProfile(UUID uniqueId, String rawIp);

    IP gatherIpInformation(UUID owner, String rawIp);

    void saveAltProfile(AltProfile altProfile);

    void loadAltProfile(UUID uniqueId, Consumer<AltProfile> consumer);

    AltProfile loadAltProfile(UUID uniqueId);

    boolean hasAltProfile(UUID uniqueId);

    void handleIpChange(AltProfile profile, String rawIp);

    void unlinkAlt(AltProfile profile, UUID altUniqueId, UUID unlinkedBy);
}
