package fr.akiramc.shared.match.win.defaults;

import fr.akiramc.shared.match.win.MatchWinData;

public interface MatchRoleWinData extends MatchWinData {
    /**
     * Returns the camp name of the winner
     *
     * @return The camp name of the winner
     */
    String getCampName();

    /**
     * Returns the role name of the winner
     *
     * @param campName The camp name of the winner
     */
    void setCampName(String campName);
}
