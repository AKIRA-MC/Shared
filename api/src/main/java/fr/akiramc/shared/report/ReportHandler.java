package fr.akiramc.shared.report;

import fr.akiramc.shared.API;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to handle reports.
 *
 * @see API#getReportHandler()
 */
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
     * Remove a report from the unmodifiable collection of reports.
     *
     * @param report The report to remove
     */
    void removeReport(Report report);

    /**
     * Get a report with the unique identifier.
     *
     * @param uniqueId The unique identifier of the report
     * @return The report with the unique identifier
     */
    Report getReport(UUID uniqueId);
}
