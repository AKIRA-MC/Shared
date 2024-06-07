package fr.akiramc.shared.profile.modules.heads;

import java.util.Collection;

public interface ProfileHeads {
    /**
     * @param eventId The event id
     * @return The found heads
     */
    Collection<HeadData> getFoundHeads(String eventId);

    /**
     * @param eventId The event id
     * @param head    The head to add
     */
    void addFoundHead(String eventId, HeadData head);

    /**
     * @param eventId The event id
     * @param head    The head to remove
     */
    void removeFoundHead(String eventId, HeadData head);

    /**
     * @param eventId The event id
     * @param headId  The head id
     * @return The head
     */
    HeadData getHead(String eventId, int headId);
}
