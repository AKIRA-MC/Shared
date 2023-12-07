package fr.akiramc.shared.history.profile.defaults.data;

import java.util.UUID;

public interface ProfileDeathData {
    UUID getKillerUniqueId();

    void setKillerUniqueId(UUID killerUniqueId);

    long getDeathTime();

    void setDeathTime(long deathTime);

    boolean isDead();
}
