package fr.akiramc.shared.report;

import java.util.UUID;

/**
 * Represents a Report in the report system
 */
public interface Report {
    /**
     * Get the unique identifier of the report.
     *
     * @return The unique identifier of the report.
     */
    UUID getUniqueId();

    /**
     * Get the unique identifier of the reporter.
     *
     * @return The unique identifier of the reporter.
     */
    UUID getReporter();

    /**
     * Get the unique identifier of the player that has been reported.
     *
     * @return The unique identifier of the player that has been reported.
     */
    UUID getReported();

    /**
     * Get the reason for the report.
     *
     * @return The reason for the report.
     */
    String getReason();

    /**
     * Get the creation time of the report in milliseconds.
     *
     * @return The creation time of the report in milliseconds.
     */
    long getCreationTime();
}
