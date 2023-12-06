package fr.akiramc.shared.history;

import fr.akiramc.shared.history.impl.ClientUHCHistory;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum HistoryType {

    UHC(ClientUHCHistory.class)

    ;

    private final Class<? extends ClientHistory> clientHistoryClass;

}
