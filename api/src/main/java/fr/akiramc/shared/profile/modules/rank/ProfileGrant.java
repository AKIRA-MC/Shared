package fr.akiramc.shared.profile.modules.rank;

import fr.akiramc.shared.rank.Rank;

import java.util.UUID;

public interface ProfileGrant {
    /**
     * @return The id of the grant
     */
    UUID getId();

    /**
     * @return The id of the rank
     */
    String getRankId();

    /**
     * @return The date when the grant was added
     */
    long getDuration();

    /**
     * @return The date when the grant will expire
     */
    long getExpiration();

    /**
     * @return The date when the grant was executed
     */
    long getExecutedAt();

    /**
     * @return The issuer of the grant
     */
    UUID getIssuer();

    /**
     * @return The reason of the grant
     */
    boolean isActive();

    /**
     * @return The reason of the grant
     */
    String getReason();

    /**
     * @return If the grant is the default rank
     */
    boolean isDefault();

    /**
     * @return The rank of the grant
     */
    Rank getRank();
}
