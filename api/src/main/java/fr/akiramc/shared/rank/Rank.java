package fr.akiramc.shared.rank;

/**
 * Represents a rank in the rank system
 */
public interface Rank {
    /**
     * Get the unique identifier of the rank
     *
     * @return The unique identifier of the rank
     */
    String getId();

    /**
     * Get the name of the rank
     *
     * @return The name of the rank
     */
    String getName();

    /**
     * Set the name of the rank
     *
     * @param name The name of the rank
     */
    void setName(String name);

    /**
     * Get the prefix of the rank
     *
     * @return The prefix of the rank
     */
    String getPrefix();

    /**
     * Set the prefix of the rank
     *
     * @param prefix The prefix of the rank
     */
    void setPrefix(String prefix);

    /**
     * Get the weight of the rank (used for sorting and permissions)
     *
     * @return The weight of the rank
     */
    int getWeight();

    /**
     * Set the weight of the rank (used for sorting and permissions)
     *
     * @param weight The weight of the rank
     */
    void setWeight(int weight);

    /**
     * Get if the rank has unlimited hosts
     *
     * @return If the rank has unlimited hosts
     */
    boolean isUnlimitedHosts();

    /**
     * Set if the rank has unlimited hosts
     *
     * @param unlimitedHosts If the rank has unlimited hosts
     */
    void setUnlimitedHosts(boolean unlimitedHosts);

    /**
     * Get if the rank has the moderator permission
     *
     * @return If the rank has the moderator permission
     */
    boolean isModerator();

    /**
     * Set if the rank has the moderator permission
     *
     * @param moderator If the rank has the moderator permission
     */
    void setModerator(boolean moderator);

    /**
     * Get if the rank has the administrator permission
     *
     * @return If the rank has the administrator permission
     */
    boolean isAdministrator();

    /**
     * Set if the rank has the administrator permission
     *
     * @param administrator If the rank has the administrator permission
     */
    void setAdministrator(boolean administrator);

    /**
     * An invisible is typically used for permissions, an invisible is not shown anywhere.
     *
     * @return If the rank is invisible
     */
    boolean isInvisible();

    /**
     * Set if the rank is invisible
     *
     * @param invisible If the rank is invisible
     */
    void setInvisible(boolean invisible);

    /**
     * Typically, every rank should have a space after the prefix except for the default rank.
     *
     * @return If there should be a space after the prefix
     */
    boolean isSpaceAfterPrefix();
}
