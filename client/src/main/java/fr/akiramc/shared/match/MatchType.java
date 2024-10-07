package fr.akiramc.shared.match;

import fr.akiramc.shared.match.defaults.MatchUHC;
import fr.akiramc.shared.match.impl.ClientMatchAS;
import fr.akiramc.shared.match.impl.ClientMatchJJK;
import fr.akiramc.shared.match.profile.defaults.MatchUHCProfile;
import fr.akiramc.shared.match.win.MatchWinData;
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

    public static <T extends MatchUHC<MatchUHCProfile, MatchWinData>> MatchType fromClass(Class<T> type) {
        for (MatchType matchType : values()) {
            if (type.isAssignableFrom(matchType.getMatchClass())) {
                return matchType;
            }
        }
        return null;
    }
}
