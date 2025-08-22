package fr.akiramc.shared.rank;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.rank.ProfileGrant;
import fr.akiramc.shared.rank.shop.ShopItem;

import java.util.Collection;

/**
 * Represents the rank handler that is used to manage ranks.
 *
 * @see API#getRankHandler()
 */
public interface RankHandler {
    /**
     * This method returns an unmodifiable collection of all ranks.
     * To edit the collection use {@link #addRank(Rank)}, {@link #removeRank(Rank)} and {@link #updateRank(Rank)}.
     *
     * @return A collection of all ranks
     */
    Collection<Rank> getRanks();

    /**
     * This method refreshes the ranks from the database.
     */
    void refreshRanks();

    /**
     * This method returns the rank with the unique identifier.
     *
     * @param id The unique identifier of the rank
     * @return The rank with the unique identifier
     */
    Rank getRank(String id);

    /**
     * Adds a rank to the database.
     *
     * @param rank The rank to add
     */
    void addRank(Rank rank);

    /**
     * Removes a rank from the database.
     *
     * @param rank The rank to remove
     */
    void removeRank(Rank rank);

    /**
     * Updates a rank in the database, overwriting the previous data.
     *
     * @param rank The rank to update
     */
    void updateRank(Rank rank);

    /**
     * The default grant typically has the default rank and an infinite duration.
     *
     * @return The default grant for a profile.
     */
    ProfileGrant getDefaultGrant();

    void handlePurchase(Profile profile, ShopItem shopItem);
}
