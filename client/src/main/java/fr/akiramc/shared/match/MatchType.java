package fr.akiramc.shared.match;

import fr.akiramc.shared.match.impl.ClientMatchAS;
import fr.akiramc.shared.match.impl.ClientMatchJJK;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MatchType {
    JJK(ClientMatchJJK.class),
    ALL_STARS(ClientMatchAS.class);

    private final Class<? extends ClientMatch> matchClass;

    public static MatchType fromName(String name) {
        for (MatchType type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return type;
            }
        }
        return null;
    }
}
