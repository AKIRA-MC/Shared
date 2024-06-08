package fr.akiramc.shared.profile.modules.inventory;

import java.util.Map;

/**
 * Contains the inventory of the player
 */
public interface ProfileInventory {
    /**
     * Returns the inventory of the player
     *
     * @return The inventory of the player
     * @deprecated
     */
    @Deprecated
    Map<Integer, Integer> getJumpForceInventory();
}
