package fr.akiramc.shared.guild.modules.member;

/**
 * This enum represents the role of a guild member. The role of a guild member is the rank of the member in the guild.
 */
public enum GuildRole {
    /**
     * The leader of the guild
     * <p>
     * The leader of the guild has the highest permissions and there
     * can only be one leader in a guild
     */
    LEADER("Leader"),
    /**
     * The officer of the guild
     * <p>
     * The officer of the guild has the second highest permissions
     * and can manage some elements of the guild
     */
    OFFICER("Officier"),
    /**
     * The member of the guild
     * <p>
     * The member of the guild has no permission
     */
    MEMBER("Membre");

    private final String name;

    /**
     * Creates a new role with the given name
     *
     * @param name The name of the role
     */
    GuildRole(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the role
     *
     * @return The name of the role
     */
    public String getName() {
        return name;
    }
}
