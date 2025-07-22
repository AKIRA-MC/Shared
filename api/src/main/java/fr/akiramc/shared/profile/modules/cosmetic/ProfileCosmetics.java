package fr.akiramc.shared.profile.modules.cosmetic;

import java.util.Map;
import java.util.Set;

/**
 * Represents the cosmetic system of a profile
 */
public interface ProfileCosmetics {

    /**
     * Returns the set of unlocked cosmetics, the set is unmodifiable and should be modified using the
     * {@link #addCosmetic(String)} and {@link #removeCosmetic(String)} methods
     * <p>
     * Since the method returns a set of names, the names are not guaranteed to be valid
     *
     * @return The set of unlocked cosmetic names
     */
    Set<String> getUnlocked();

    /**
     * Adds a cosmetic to the unlocked set
     *
     * @param cosmetic The name of the cosmetic to add to the unlocked set
     * @return true if the cosmetic was successfully added, false if it was already present
     */
    boolean addCosmetic(String cosmetic);

    /**
     * Removes a cosmetic from the unlocked set
     *
     * @param cosmetic The name of the cosmetic to remove from the unlocked set
     * @return true if the cosmetic was successfully removed, false if it was not present
     */
    boolean removeCosmetic(String cosmetic);

    /**
     * Checks if a cosmetic is unlocked
     *
     * @param cosmetic The name of the cosmetic to check
     * @return If the cosmetic is unlocked
     */
    boolean hasCosmetic(String cosmetic);

    /**
     * Returns the map of equipped cosmetics by category, the map is unmodifiable and should be modified using the
     * {@link #setEquipped(String, String)} and {@link #removeEquipped(String)} methods
     *
     * @return The map of equipped cosmetics (category -> cosmetic id)
     */
    Map<String, String> getEquipped();

    /**
     * Sets the equipped cosmetic for a specific category
     *
     * @param category The category of the cosmetic
     * @param cosmetic The name of the cosmetic to equip
     */
    void setEquipped(String category, String cosmetic);

    /**
     * Gets the equipped cosmetic for a specific category
     *
     * @param category The category to get the equipped cosmetic from
     * @return The id of the equipped cosmetic, or null if none is equipped
     */
    String getEquipped(String category);

    /**
     * Removes the equipped cosmetic from a specific category
     *
     * @param category The category to remove the equipped cosmetic from
     */
    void removeEquipped(String category);

    /**
     * Checks if a cosmetic is equipped in a specific category
     *
     * @param category The category to check
     * @return If a cosmetic is equipped in the category
     */
    boolean isEquipped(String category);
}