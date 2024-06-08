package fr.akiramc.shared.profile.modules.rank;

import fr.akiramc.shared.rank.Rank;

import java.util.UUID;

/**
 * Represents a grant of a rank
 */
public interface ProfileGrant {
    /**
     * Returns the id of the grant
     *
     * @return The id of the grant
     */
    UUID getId();

    /**
     * Return the string rank id of the rank
     *
     * @return The id of the rank
     */
    String getRankId();

    /**
     * Returns the date when the grant was added
     *
     * @return The date when the grant was added
     */
    long getDuration();

    /**
     * Returns the date when the grant will expire
     *
     * @return The date when the grant will expire
     */
    long getExpiration();

    /**
     * Returns the date when the grant was executed
     *
     * @return The date when the grant was executed
     */
    long getExecutedAt();

    /**
     * Returns the issuer of the grant
     *
     * @return The issuer of the grant
     */
    UUID getIssuer();

    /**
     * Returns if the grant is active
     *
     * @return If the grant is active
     */
    boolean isActive();

    /**
     * Returns the reason of the grant
     *
     * @return The reason of the grant
     */
    String getReason();

    /**
     * Returns if the grant is the default rank
     *
     * @return If the grant is the default rank
     */
    boolean isDefault();

    /**
     * Return the rank of the grant
     *
     * @return The rank of the grant
     */
    Rank getRank();
}
