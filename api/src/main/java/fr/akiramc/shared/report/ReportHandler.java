package fr.akiramc.shared.report;

import java.util.Collection;
import java.util.UUID;

public interface ReportHandler {
    void createReport(UUID reporter, UUID reported, String reason);

    void removeReport(Report report);

    Report getReport(UUID uniqueId);

    Collection<Report> getReports();
}
