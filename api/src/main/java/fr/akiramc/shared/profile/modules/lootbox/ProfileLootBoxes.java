package fr.akiramc.shared.profile.modules.lootbox;

import java.util.Map;
import java.util.UUID;

/**
 * Represents the loot box system of a profile
 */
public interface ProfileLootBoxes {

    /**
     * Returns the map of loot boxes owned by the profile, the map is unmodifiable and should be modified using the
     * {@link #addLootBox(LootBox)} and {@link #removeLootBox(UUID)} methods
     *
     * @return The map of loot boxes (UUID -> LootBox)
     */
    Map<UUID, ? extends LootBox> getLootBoxes();

    /**
     * Adds a loot box to the profile
     *
     * @param lootBox The loot box to add to the profile
     * @return true if the loot box was successfully added, false if it was already present
     */
    boolean addLootBox(LootBox lootBox);

    /**
     * Removes a loot box from the profile
     *
     * @param uniqueId The unique identifier of the loot box to remove
     * @return true if the loot box was successfully removed, false if it was not present
     */
    boolean removeLootBox(UUID uniqueId);

    /**
     * Checks if a loot box exists in the profile
     *
     * @param uniqueId The unique identifier of the loot box to check
     * @return true if the loot box exists, false otherwise
     */
    boolean hasLootBox(UUID uniqueId);
}