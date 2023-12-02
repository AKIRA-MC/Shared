package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface UHCServerData extends BukkitServerData {
    String getCustomName();

    UHCGameMode getGameMode();

    UHCStatus getStatus();

    String getHostName();

    UUID getHostUniqueId();

    boolean isSpectator();

    int getGameDuration();

    int getTimeUntilPvP();

    int getTimeUntilBorder();

    int getBorderSize();

    boolean isWhitelisted();

    List<String> getWhitelist();

    List<String> getScenarios();

    List<UUID> getPlayers();

    Map<UUID, UHCBlacklist> getBlacklist();
}
