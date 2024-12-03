package fr.akiramc.shared.mode;

import fr.akiramc.shared.mode.npc.ModeNPC;
import fr.akiramc.shared.mode.price.ModePrice;
import fr.akiramc.shared.mode.statistics.ModeStatistics;

import java.util.Collection;
import java.util.UUID;

public interface Mode {
    String getId();

    long getCreatedAt();

    String getName();

    void setName(String name);

    String getDisplayName();

    void setDisplayName(String displayName);

    String getDocumentation();

    void setDocumentation(String documentation);

    String getServiceName();

    void setServiceName(String serviceName);

    String getVersion();

    void setVersion(String version);

    String getDisplayItem();

    void setDisplayItem(String displayItem);

    int getPriority();

    void setPriority(int priority);

    int getWeight();

    void setWeight(int weight);

    boolean isEnable();

    void setEnable(boolean enable);

    boolean isInvisible();

    void setInvisible(boolean invisible);

    boolean isOnlyPrivate();

    void setOnlyPrivate(boolean onlyPrivate);

    boolean isDevMode();

    void setDevMode(boolean devMode);

    boolean isHostable();

    void setHostable(boolean hostable);

    boolean isQueue();

    void setQueue(boolean queue);

    ModeNPC getNpc();

    ModeStatistics getStatistics();

    ModePrice getPrice();

    ModeType getType();

    Collection<UUID> getUnlimitedHosts();

    void addUnlimitedHost(UUID uuid);

    void removeUnlimitedHost(UUID uuid);

    void clearUnlimitedHosts();

    boolean isUnlimitedHost(UUID uuid);

    Collection<UUID> getBlacklists();

    void addBlacklist(UUID uuid);

    void removeBlacklist(UUID uuid);

    void clearBlacklists();

    boolean isBlacklist(UUID uuid);

    Collection<UUID> getPermissions();

    void addPermission(UUID uuid);

    void removePermission(UUID uuid);

    void clearPermissions();

    boolean hasPermission(UUID uuid);
}
