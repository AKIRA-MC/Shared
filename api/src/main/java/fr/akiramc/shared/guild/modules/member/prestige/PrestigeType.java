package fr.akiramc.shared.guild.modules.member.prestige;

/**
 * This enum represents the prestige type. The prestige type is the type of the prestige and the experience needed to reach the prestige.
 */
public enum PrestigeType {
    REDSTONE_IV("Redstone IV", "§c", 1000),
    REDSTONE_III("Redstone III", "§c", 2000),
    REDSTONE_II("Redstone II", "§c", 3000),
    REDSTONE_I("Redstone I", "§c", 4000),
    LAPIS_IV("Lapis IV", "§9", 5000),
    LAPIS_III("Lapis III", "§9", 6000),
    LAPIS_II("Lapis II", "§9", 7000),
    LAPIS_I("Lapis I", "§9", 8000),
    COAL_IV("Coal IV", "§8", 9000),
    COAL_III("Coal III", "§8", 10000),
    COAL_II("Coal II", "§8", 11000),
    COAL_I("Coal I", "§8", 12000),
    IRON_IV("Iron IV", "§7", 13000),
    IRON_III("Iron III", "§7", 14000),
    IRON_II("Iron II", "§7", 15000),
    IRON_I("Iron I", "§7", 16000),
    GOLD_IV("Gold IV", "§6", 17000),
    GOLD_III("Gold III", "§6", 18000),
    GOLD_II("Gold II", "§6", 19000),
    GOLD_I("Gold I", "§6", 20000),
    DIAMOND_IV("Diamond IV", "§b", 21000),
    DIAMOND_III("Diamond III", "§b", 22000),
    DIAMOND_II("Diamond II", "§b", 23000),
    DIAMOND_I("Diamond I", "§b", 24000),
    EMERALD_IV("Emerald IV", "§a", 25000),
    EMERALD_III("Emerald III", "§a", 26000),
    EMERALD_II("Emerald II", "§a", 27000),
    EMERALD_I("Emerald I", "§a", 28000),
    OBSIDIAN_IV("Obsidian IV", "§5", 29000),
    OBSIDIAN_III("Obsidian III", "§5", 30000),
    OBSIDIAN_II("Obsidian II", "§5", 31000),
    OBSIDIAN_I("Obsidian I", "§5", 32000);

    private final String name;
    private final String color;
    private final int experienceNeeded;

    /**
     * @param name             The name of the prestige
     * @param color            The color of the prestige
     * @param experienceNeeded The experience needed to reach the prestige
     */
    PrestigeType(String name, String color, int experienceNeeded) {
        this.name = name;
        this.color = color;
        this.experienceNeeded = experienceNeeded;
    }

    /**
     * @return The name of the prestige
     */
    public String getName() {
        return name;
    }

    /**
     * @return The color of the prestige
     */
    public String getColor() {
        return color;
    }

    /**
     * @return The experience needed to reach the prestige
     */
    public int getExperienceNeeded() {
        return experienceNeeded;
    }

    /**
     * @param experience The experience to check
     * @return The prestige type from the experience
     */
    public static PrestigeType getFromExperience(int experience) {
        for (PrestigeType prestigeType : values()) {
            if (experience < prestigeType.getExperienceNeeded()) {
                return prestigeType;
            }
        }
        return OBSIDIAN_I;
    }
}
