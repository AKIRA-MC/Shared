package fr.akiramc.shared.match.defaults;

import fr.akiramc.shared.match.profile.defaults.MatchNNTProfile;
import fr.akiramc.shared.match.win.defaults.MatchRoleWinData;

/**
 * This interface is used to represent the match of a player in the AllStars game.
 */
public interface MatchNNT<P extends MatchNNTProfile, W extends MatchRoleWinData> extends MatchUHC<P, W> {

}
