package fr.akiramc.shared.profile.modules.lootbox;

import java.util.UUID;

/**
 * Represents a loot box item that can be obtained and opened by a player
 */
public interface LootBox {

    /**
     * Returns the unique identifier of this loot box
     *
     * @return The unique identifier (UUID) of the loot box
     */
    UUID getUniqueId();

    /**
     * Returns the timestamp when this loot box was received
     *
     * @return The timestamp in milliseconds when the loot box was received
     */
    long getReceivedAt();

    /**
     * Returns the type of this loot box
     *
     * @return The type of the loot box (e.g., UHC, PRACTICE)
     */
    LootBoxType getType();

    /**
     * Returns the rarity level of this loot box
     *
     * @return The rarity of the loot box (COMMON, RARE, LEGENDARY)
     */
    LootBoxRarity getRarity();

}