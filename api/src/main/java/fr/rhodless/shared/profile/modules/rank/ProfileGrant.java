package fr.rhodless.shared.profile.modules.rank;

import fr.rhodless.shared.rank.Rank;

import java.util.UUID;

public interface ProfileGrant {
    UUID getId();

    String getRankId();

    long getDuration();

    long getExpiration();

    long getExecutedAt();

    UUID getIssuer();

    boolean isActive();

    String getReason();

    boolean isDefault();

    Rank getRank();
}
