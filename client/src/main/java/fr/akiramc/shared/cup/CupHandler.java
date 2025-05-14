package fr.akiramc.shared.cup;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.cup.scratti.ScrattiCup;
import lombok.Getter;

@Getter
public class CupHandler {
    private final ClientAPI clientAPI;

    private final ScrattiCup scrattiCup;

    public CupHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.scrattiCup = new ScrattiCup(clientAPI);
    }
}
