package fr.akiramc.shared.history.win.defaults;

import fr.akiramc.shared.history.win.HistoryWinData;

public interface HistoryRoleWinData extends HistoryWinData {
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
