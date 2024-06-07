package fr.akiramc.shared.profile.modules.staff;

public interface ProfileStaff {
    /**
     * @return If the player is staff
     */
    boolean isStaff();

    /**
     * @param staff If the player is staff
     */
    void setStaff(boolean staff);

    /**
     * @return If the player has enabled staff chat
     */
    boolean isStaffChat();

    /**
     * @param staffChat The staff chat to set
     */
    void setStaffChat(boolean staffChat);

    /**
     * @return If the player is vanished
     */
    boolean isVanish();

    /**
     * @param vanish If the player is vanished
     */
    void setVanish(boolean vanish);

    /**
     * @return If the player is in social spy
     */
    boolean isSocialSpy();

    /**
     * @param socialSpy If the player is in social spy
     */
    void setSocialSpy(boolean socialSpy);
}
