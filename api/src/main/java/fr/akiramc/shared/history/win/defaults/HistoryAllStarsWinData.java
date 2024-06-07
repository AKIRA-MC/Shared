package fr.akiramc.shared.history.win.defaults;

import fr.akiramc.shared.history.win.HistoryWinData;

public interface HistoryAllStarsWinData extends HistoryWinData {
    /**
     * @return The camp name of the winner
     */
    String getCampName();

    /**
     * @param campName The camp name of the winner
     */
    void setCampName(String campName);
}
