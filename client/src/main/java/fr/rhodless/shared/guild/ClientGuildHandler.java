package fr.rhodless.shared.guild;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.guild.protocol.delete.GuildDeletePacket;
import fr.rhodless.shared.guild.protocol.update.GuildUpdatePacket;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import lombok.Getter;

import java.util.*;
import java.util.function.Consumer;

@Getter
public class ClientGuildHandler implements GuildHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, Guild> loadedGuildsMap = new HashMap<>();
    private final IMap<UUID, ClientGuild> guilds;
    private final IMap<String, UUID> nameToId;

    public ClientGuildHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.guilds = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.GUILDS_MAP);
        this.nameToId = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.GUILDS_NAME_TO_UUID_MAP);
    }

    @Override
    public Collection<Guild> getLoadedGuilds() {
        return Collections.unmodifiableCollection(loadedGuildsMap.values());
    }

    @Override
    public Guild getGuild(UUID id) {
        return loadedGuildsMap.get(id);
    }

    @Override
    public Guild getGuildFromPlayer(UUID player) {
        for (Guild guild : loadedGuildsMap.values()) {
            if (guild.getMembers().stream().anyMatch(member -> member.getUniqueId().equals(player))) {
                return guild;
            }
        }

        return null;
    }

    @Override
    public void loadGuild(UUID id, Consumer<Guild> consumer) {
        if (this.loadedGuildsMap.containsKey(id)) {
            consumer.accept(this.loadedGuildsMap.get(id));
        } else {
            this.guilds.getAsync(id).thenAccept(guild -> {
                if (guild != null) {
                    this.loadedGuildsMap.put(guild.getId(), guild);
                }

                consumer.accept(guild);
            });
        }
    }

    public Guild loadGuildSync(UUID id) {
        if (this.loadedGuildsMap.containsKey(id)) {
            return this.loadedGuildsMap.get(id);
        } else {
            Guild guild = this.guilds.get(id);
            if (guild != null) {
                this.loadedGuildsMap.put(guild.getId(), guild);
            }

            return guild;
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
        this.guilds.putAsync(guild.getId(), (ClientGuild) guild);
        this.nameToId.putAsync(guild.getName().toLowerCase(), guild.getId());

        clientAPI.getMongoHandler().getGuildCollection().saveGuild((ClientGuild) guild).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new GuildUpdatePacket((ClientGuild) guild));
    }

    @Override
    public void createGuild(Guild guild) {
        this.guilds.putAsync(guild.getId(), (ClientGuild) guild);
        this.nameToId.putAsync(guild.getName().toLowerCase(), guild.getId());

        clientAPI.getMongoHandler().getGuildCollection().saveGuild((ClientGuild) guild).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new GuildUpdatePacket((ClientGuild) guild, true));
    }

    @Override
    public boolean exists(String name) {
        return nameToId.containsKey(name.toLowerCase());
    }

    @Override
    public void deleteGuild(Guild guild) {
        this.guilds.removeAsync(guild.getId());
        this.nameToId.removeAsync(guild.getName().toLowerCase());
        this.loadedGuildsMap.remove(guild.getId());

        clientAPI.getMongoHandler().getGuildCollection().deleteGuild(guild.getId()).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new GuildDeletePacket(guild.getId()));
    }
}
