package fr.rhodless.shared.profile.modules.block;

import java.util.Collection;

public interface ProfileBlocks {
    Collection<String> getIgnoredPlayers();

    boolean isIgnored(String ignoredPlayer);

    void addIgnored(String ignoredPlayer);

    void removeIgnored(String ignoredPlayer);
}
