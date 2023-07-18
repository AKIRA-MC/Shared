package fr.rhodless.shared.guild;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import lombok.Getter;

import java.util.*;
import java.util.function.Consumer;

@Getter
public class ClientGuildHandler implements GuildHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Guild> loadedGuilds = new HashMap<>();
    private final IMap<UUID, Guild> guilds;

    public ClientGuildHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.guilds = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.GUILDS_MAP);
    }

    @Override
    public Collection<Guild> getLoadedGuilds() {
        return Collections.unmodifiableCollection(loadedGuilds.values());
    }

    @Override
    public Guild getGuild(UUID id) {
        return loadedGuilds.get(id);
    }

    @Override
    public Guild getGuildFromPlayer(UUID player) {
        for (Guild guild : loadedGuilds.values()) {
            if (guild.getMembers().stream().anyMatch(member -> member.getUniqueId().equals(player))) {
                return guild;
            }
        }

        return null;
    }

    @Override
    public void loadGuild(UUID id, Consumer<Guild> consumer) {
        if (this.loadedGuilds.containsKey(id)) {
            consumer.accept(this.loadedGuilds.get(id));
        } else {
            this.guilds.getAsync(id).thenAccept(guild -> {
                if (guild != null) {
                    this.loadedGuilds.put(guild.getId(), guild);
                }

                consumer.accept(guild);
            });
        }
    }

    @Override
    public void loadGuildFromPlayer(UUID player, Consumer<Guild> consumer) {
        clientAPI.getProfileHandler().loadProfile(player, profile -> {
            UUID guildId = profile.getGuildId();
            if (guildId == null) {
                consumer.accept(null);
                return;
            }

            loadGuild(guildId, consumer);
        });
    }

    @Override
    public void saveGuild(Guild guild) {
        this.guilds.putAsync(guild.getId(), guild);
    }
}
