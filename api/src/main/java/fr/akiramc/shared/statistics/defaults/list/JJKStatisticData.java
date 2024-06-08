package fr.akiramc.shared.statistics.defaults.list;

import fr.akiramc.shared.statistics.defaults.RoleStatisticData;

/**
 * Represents the role statistic data for a JJK game.
 */
public interface JJKStatisticData extends RoleStatisticData {
    /**
     * Returns the number of cursed spirits kills of the player
     *
     * @return The number of cursed spirits kills of the player
     */
    int getCursedSpiritsKills();

    /**
     * Sets the number of cursed spirits kills of the player
     *
     * @param cursedSpiritsKills The number of cursed spirits kills of the player
     */
    void setCursedSpiritsKills(int cursedSpiritsKills);

    /**
     * Returns the number of territory extensions received
     *
     * @return The number of territory extensions received
     */
    int getExtensionsReceived();

    /**
     * Sets the number of territory extensions received
     *
     * @param extensionsReceived The number of territory extensions received
     */
    void setExtensionsReceived(int extensionsReceived);

    /**
     * Returns the number of territory extensions given
     *
     * @return The number of territory extensions given
     */
    int getExtensionsGiven();

    /**
     * Sets the number of territory extensions given
     *
     * @param extensionsGiven The number of territory extensions given
     */
    void setExtensionsGiven(int extensionsGiven);

    /**
     * Returns the number of corpses reported
     *
     * @return The number of corpses reported
     */
    int getCorpsesReported();

    /**
     * Sets the number of corpses reported
     *
     * @param corpsesReported The number of corpses reported
     */
    void setCorpsesReported(int corpsesReported);
}
