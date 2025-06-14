package fr.akiramc.shared.ip.profile;

import fr.akiramc.shared.ip.IP;
import fr.akiramc.shared.ip.alt.Alt;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface AltProfile {
    UUID getUniqueId();

    Collection<Alt> getAlts();

    void addAlt(Alt alt);

    boolean containsAlt(UUID targetId);

    IP getLastIp();

    void setLastIp(IP lastIp);

    Collection<IP> getIps();

    void addIp(IP ip);

    boolean containsIp(String hashedIp);

    boolean isUnlocked();

    void setUnlocked(boolean unlocked);
}
