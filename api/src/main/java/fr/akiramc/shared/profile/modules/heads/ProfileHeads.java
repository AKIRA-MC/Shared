package fr.akiramc.shared.profile.modules.heads;

import java.util.Collection;

public interface ProfileHeads {
    Collection<HeadData> getFoundHeads(String eventId);

    void addFoundHead(String eventId, HeadData head);

    void removeFoundHead(String eventId, HeadData head);

    HeadData getHead(String eventId, int headId);
}
