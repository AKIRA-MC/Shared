package fr.akiramc.shared.rank;

public interface Rank {
    /**
     * @return The unique identifier of the rank
     */
    String getId();

    /**
     * @return The name of the rank
     */
    String getName();

    /**
     * @param name The name of the rank
     */
    void setName(String name);

    /**
     * @return The prefix of the rank
     */
    String getPrefix();

    /**
     * @param prefix The prefix of the rank
     */
    void setPrefix(String prefix);

    /**
     * @return The weight of the rank
     */
    int getWeight();

    /**
     * @param weight The weight of the rank
     */
    void setWeight(int weight);

    /**
     * @return If the rank has unlimited hosts
     */
    boolean isUnlimitedHosts();

    /**
     * @param unlimitedHosts If the rank has unlimited hosts
     */
    void setUnlimitedHosts(boolean unlimitedHosts);

    /**
     * @return If the rank has the moderator permission
     */
    boolean isModerator();

    /**
     * @param moderator If the rank has the moderator permission
     */
    void setModerator(boolean moderator);

    /**
     * @return If the rank has the administrator permission
     */
    boolean isAdministrator();

    /**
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
