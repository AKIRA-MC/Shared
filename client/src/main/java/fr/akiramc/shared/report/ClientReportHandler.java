package fr.akiramc.shared.report;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import lombok.Getter;

import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

@Getter
public class ClientReportHandler implements ReportHandler {

    private final ClientAPI clientAPI;
    private final IMap<UUID, ClientReport> reportsMap;

    public ClientReportHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.reportsMap = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.REPORTS_MAP);
    }

    @Override
    public void createReport(UUID reporter, UUID reported, String reason) {
        ClientReport report = new ClientReport(UUID.randomUUID(), reporter, reported, reason, System.currentTimeMillis());
        reportsMap.putAsync(report.getUniqueId(), report);
    }

    @Override
    public void removeReport(Report report) {
        if (reportsMap.containsKey(report.getUniqueId())) {
            reportsMap.removeAsync(report.getUniqueId());
        }
    }

    @Override
    public Report getReport(UUID uniqueId) {
        return reportsMap.get(uniqueId);
    }

    @Override
    public Collection<Report> getReports() {
        return Collections.unmodifiableCollection(reportsMap.values());
    }
}
