package fr.akiramc.shared.mode;

import fr.akiramc.injector.gson.annotations.SerializedName;
import fr.akiramc.shared.mode.npc.ClientModeNPC;
import fr.akiramc.shared.mode.price.ClientModePrice;
import fr.akiramc.shared.mode.statistics.ClientModeStatistics;
import fr.akiramc.shared.mode.statistics.ModeStatistics;
import fr.akiramc.shared.profile.ClientProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class ClientMode implements Mode {
    @SerializedName("_id")
    private String id;
    private String name = "NONE";
    private String serviceName = "NONE";
    private String displayName = "NONE";
    private String documentation = "NONE";

    private String version = "1.0";

    private String displayItem = "BARRIER";

    private long createdAt = System.currentTimeMillis();

    private int priority = 0;
    private int weight = 999;

    private String type = ClientModeType.NONE.getName();

    private boolean enable = false;
    private boolean invisible = false;
    private boolean onlyPrivate = false;
    private boolean devMode = false;
    private boolean hostable = false;
    private boolean queue = false;

    private Set<UUID> unlimitedHosts = new HashSet<>();
    private Set<UUID> blacklists = new HashSet<>();
    private Set<UUID> permissions = new HashSet<>();

    private ClientModeNPC npc = new ClientModeNPC();
    private ClientModeStatistics statistics = new ClientModeStatistics();
    private ClientModePrice price = new ClientModePrice();

    public ClientMode(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.serviceName = name;
        this.displayName = name;
        this.documentation = "NONE";

        this.version = "1.0";
        this.displayItem = "BARRIER";

        this.createdAt = System.currentTimeMillis();

        this.priority = 0;
        this.weight = 1000;

        this.blacklists = new HashSet<>();
        this.permissions = new HashSet<>();
        this.unlimitedHosts = new HashSet<>();

        this.type = type;

        this.npc = new ClientModeNPC();
        this.statistics = new ClientModeStatistics();
        this.price = new ClientModePrice();

        this.enable = false;
        this.invisible = false;
        this.onlyPrivate = false;
        this.devMode = false;
        this.hostable = true;
        this.queue = true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!this.getClass().isInstance(o)) {
            return false;
        }

        ClientMode that = (ClientMode) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public ModeType getType() {
        return ClientModeType.fromName(type);
    }

    @Override
    public Collection<UUID> getUnlimitedHosts() {
        return Collections.unmodifiableCollection(unlimitedHosts);
    }

    @Override
    public void addUnlimitedHost(UUID uuid) {
        this.unlimitedHosts.add(uuid);
    }

    @Override
    public void removeUnlimitedHost(UUID uuid) {
        this.unlimitedHosts.remove(uuid);
    }

    @Override
    public void clearUnlimitedHosts() {
        this.unlimitedHosts.clear();
    }

    @Override
    public boolean isUnlimitedHost(UUID uuid) {
        return this.unlimitedHosts.contains(uuid);
    }

    @Override
    public Collection<UUID> getBlacklists() {
        return Collections.unmodifiableCollection(blacklists);
    }

    @Override
    public void addBlacklist(UUID uuid) {
        this.blacklists.add(uuid);
    }

    @Override
    public void removeBlacklist(UUID uuid) {
        this.blacklists.remove(uuid);
    }

    @Override
    public void clearBlacklists() {
        this.blacklists.clear();
    }

    @Override
    public boolean isBlacklist(UUID uuid) {
        return this.blacklists.contains(uuid);
    }

    @Override
    public Collection<UUID> getPermissions() {
        return Collections.unmodifiableCollection(permissions);
    }

    @Override
    public void addPermission(UUID uuid) {
        this.permissions.add(uuid);
    }

    @Override
    public void removePermission(UUID uuid) {
        this.permissions.remove(uuid);
    }

    @Override
    public void clearPermissions() {
        this.permissions.clear();
    }

    @Override
    public boolean hasPermission(UUID uuid) {
        return this.permissions.contains(uuid);
    }
}
