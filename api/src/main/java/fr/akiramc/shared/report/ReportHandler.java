package fr.akiramc.shared.report;

import java.util.Collection;
import java.util.UUID;

public interface ReportHandler {
    /**
     * Create a report for a player.
     *
     * @param reporter The unique identifier of the reporter
     * @param reported The unique identifier of the player that has been reported
     * @param reason   The reason for the report
     */
    void createReport(UUID reporter, UUID reported, String reason);

    /**
     * This method returns an unmodifiable collection of all reports.
     * To edit the collection use {@link #createReport(UUID, UUID, String)} and {@link #removeReport(Report)}.
     *
     * @return An unmodifiable collection of all reports
     */
    Collection<Report> getReports();

    /**
     * @param report The report to remove
     */
    void removeReport(Report report);

    /**
     * @param uniqueId The unique identifier of the report
     * @return The report with the unique identifier
     */
    Report getReport(UUID uniqueId);
}
