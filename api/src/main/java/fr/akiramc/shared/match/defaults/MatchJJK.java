package fr.akiramc.shared.match.defaults;

import fr.akiramc.shared.match.profile.defaults.MatchJJKProfile;
import fr.akiramc.shared.match.win.defaults.MatchRoleWinData;

/**
 * This interface is used to represent the match of a player in the JJK game.
 */
public interface MatchJJK<P extends MatchJJKProfile, W extends MatchRoleWinData> extends MatchUHC<P, W> {

}
