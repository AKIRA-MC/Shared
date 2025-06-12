package fr.akiramc.shared.ip.alt;

import fr.akiramc.shared.ip.IP;

import java.util.UUID;

public interface Alt {
    UUID getTargetId();

    long getDate();

    void setDate(long date);

    int getCount();

    void setCount(int count);

    boolean isUnlinked();

    void setUnlinked(boolean unlinked);

    IP getLinkedIp();

    void setLinkedIp(IP linkedIp);

    UUID getUnlinkedBy();

    void setUnlinkedBy(UUID unlinkedBy);

    long getUnlinkedDate();

    void setUnlinkedDate(long unlinkedDate);
}
