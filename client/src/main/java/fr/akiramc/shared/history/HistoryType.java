package fr.akiramc.shared.history;

import fr.akiramc.shared.history.impl.ClientHistoryAllStars;
import fr.akiramc.shared.history.impl.ClientHistoryJJK;
import fr.akiramc.shared.history.impl.ClientHistoryWano;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum HistoryType {
    JJK(ClientHistoryJJK.class),
    WANO(ClientHistoryWano.class),
    ALL_STARS(ClientHistoryAllStars.class);

    private final Class<? extends ClientHistory> clientHistoryClass;

    public static HistoryType fromName(String name) {
        for (HistoryType type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return type;
            }
        }
        return null;
    }
}
