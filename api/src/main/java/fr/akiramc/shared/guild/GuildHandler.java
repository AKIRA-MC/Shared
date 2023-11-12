package fr.akiramc.shared.guild;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

public interface GuildHandler {
    Collection<Guild> getLoadedGuilds();

    Guild getGuild(UUID id);

    Guild getGuildFromPlayer(UUID player);

    void loadGuild(UUID id, Consumer<Guild> consumer);

    Guild loadGuildSync(UUID id);

    void loadGuildFromPlayer(UUID player, Consumer<Guild> consumer);

    void saveGuild(Guild guild);

    void createGuild(Guild guild);

    boolean exists(String name);

    void deleteGuild(Guild guild);
}
