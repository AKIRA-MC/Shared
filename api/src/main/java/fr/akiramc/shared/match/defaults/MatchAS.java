package fr.akiramc.shared.match.defaults;

import fr.akiramc.shared.match.profile.defaults.MatchASProfile;
import fr.akiramc.shared.match.win.MatchWinData;

/**
 * This interface is used to represent the match of a player in the AllStars game.
 */
public interface MatchAS<P extends MatchASProfile, W extends MatchWinData> extends MatchUHC<P, W> {

}
