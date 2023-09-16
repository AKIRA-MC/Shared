package fr.akiramc.shared.profile.modules.alts;

import java.util.Collection;
import java.util.UUID;

public interface ProfileAlts {

    Collection<Alt> getAlts();

    boolean isAlt(UUID alt);

    void addAlt(Alt alt);

    void removeAlt(UUID alt);

    Collection<Alt> getMatchingAlts(String ip);

    void refresh();

}
