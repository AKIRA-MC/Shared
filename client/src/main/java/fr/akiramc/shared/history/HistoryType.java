package fr.akiramc.shared.history;

import fr.akiramc.shared.history.impl.ClientHistoryJJK;
import fr.akiramc.shared.history.impl.ClientHistoryJumpForce;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum HistoryType {

    JJK(ClientHistoryJJK.class),
    JUMP_FORCE(ClientHistoryJumpForce.class),

    ;

    private final Class<? extends ClientHistory> clientHistoryClass;

}
