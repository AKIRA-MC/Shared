package fr.akiramc.shared.cup.scratti;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.cup.scratti.collection.ScrattiCollection;
import fr.akiramc.shared.cup.scratti.protocol.TeamUpdateListener;
import fr.akiramc.shared.cup.scratti.protocol.TeamUpdatePacket;
import lombok.Getter;

import java.util.*;

@Getter
public class ScrattiCup {
    private final ClientAPI clientAPI;

    private final ScrattiCollection collection;

    private final Map<String, ScrattiTeam> teamsMap = new HashMap<>();

    public ScrattiCup(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.collection = new ScrattiCollection(clientAPI.getMongoHandler());

        collection.findAll(ScrattiTeam.class).subscribe(scrattiTeam -> teamsMap.put(scrattiTeam.getName(), scrattiTeam));

        clientAPI.getProtocolHandler().registerAdapter(TeamUpdatePacket.class, new TeamUpdateListener(this));
    }

    public Collection<ScrattiTeam> getTeams() {
        return Collections.unmodifiableCollection(teamsMap.values());
    }

    public boolean exists(String teamName) {
        return teamsMap.keySet().stream().anyMatch(name -> name.equalsIgnoreCase(teamName));
    }

    public void addTeam(ScrattiTeam team) {
        updateTeam(team);
    }

    public void updateTeam(ScrattiTeam team) {
        teamsMap.put(team.getName(), team);
        collection.saveTeam(team).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new TeamUpdatePacket(team, false));
    }

    public ScrattiTeam getTeam(String teamName) {
        return teamsMap.get(teamName);
    }

    public ScrattiTeam getTeam(UUID playerId) {
        return teamsMap.values().stream()
                .filter(team -> team.getMembers().contains(playerId))
                .findFirst()
                .orElse(null);
    }

    public void removeTeam(String teamName) {
        ScrattiTeam team = teamsMap.remove(teamName);
        collection.removeTeam(team.getName()).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new TeamUpdatePacket(team, true));
    }
}
