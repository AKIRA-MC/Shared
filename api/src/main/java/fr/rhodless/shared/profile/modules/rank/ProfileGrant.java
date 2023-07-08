package fr.rhodless.shared.profile.modules.rank;

import java.util.UUID;

public interface ProfileGrant {
    String getRankId();

    long getDuration();

    long getExpiration();

    long getExecutedAt();

    UUID getIssuer();

    boolean isActive();

    String getReason();
}
