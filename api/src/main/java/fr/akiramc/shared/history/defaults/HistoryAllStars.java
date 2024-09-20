package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
import fr.akiramc.shared.history.win.defaults.HistoryRoleWinData;

/**
 * This interface is used to represent the history of a player in the AllStars game.
 */
public interface HistoryAllStars<P extends HistoryAllStarsProfile, W extends HistoryRoleWinData> extends HistoryUHC<P, W> {

}
