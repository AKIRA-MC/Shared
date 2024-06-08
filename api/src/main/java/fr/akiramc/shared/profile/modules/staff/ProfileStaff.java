package fr.akiramc.shared.profile.modules.staff;

/**
 * This interface is used to define the staff module of a profile.
 */
public interface ProfileStaff {
    /**
     * Returns if the player is staff.
     *
     * @return If the player is staff
     */
    boolean isStaff();

    /**
     * Sets if the player is staff.
     *
     * @param staff If the player is staff
     */
    void setStaff(boolean staff);

    /**
     * Returns if the player has enabled staff chat.
     *
     * @return If the player has enabled staff chat
     */
    boolean isStaffChat();

    /**
     * Sets the staff chat.
     *
     * @param staffChat The staff chat to set
     */
    void setStaffChat(boolean staffChat);

    /**
     * Returns if the player is vanished.
     *
     * @return If the player is vanished
     */
    boolean isVanish();

    /**
     * Sets if the player is vanished.
     *
     * @param vanish If the player is vanished
     */
    void setVanish(boolean vanish);

    /**
     * Returns if the player is in social spy.
     *
     * @return If the player is in social spy
     */
    boolean isSocialSpy();

    /**
     * Sets if the player is in social spy.
     *
     * @param socialSpy If the player is in social spy
     */
    void setSocialSpy(boolean socialSpy);
}
