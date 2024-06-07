package fr.akiramc.shared.report;

import java.util.UUID;

public interface Report {
    /**
     * @return The unique identifier of the report.
     */
    UUID getUniqueId();

    /**
     * @return The unique identifier of the reporter.
     */
    UUID getReporter();

    /**
     * @return The unique identifier of the player that has been reported.
     */
    UUID getReported();

    /**
     * @return The reason for the report.
     */
    String getReason();

    /**
     * @return The creation time of the report in milliseconds.
     */
    long getCreationTime();
}
