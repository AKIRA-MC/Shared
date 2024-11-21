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

    void setStaffChat(boolean staffChat);

    boolean isAlerts();

    void setAlerts(boolean alerts);
}
