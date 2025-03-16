package fr.akiramc.shared.match.defaults;

import fr.akiramc.shared.match.profile.defaults.MatchRoleProfile;
import fr.akiramc.shared.match.win.MatchWinData;

/**
 * This interface is used to represent the match of a player in the AllStars game.
 */
public interface MatchRole<P extends MatchRoleProfile, W extends MatchWinData> extends MatchUHC<P, W> {

}
