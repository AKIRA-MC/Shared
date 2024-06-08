package fr.akiramc.shared.profile.modules.heads;

import java.util.Collection;

/**
 * Represents the profile heads
 */
public interface ProfileHeads {
    /**
     * Returns the found heads
     *
     * @param eventId The event id
     * @return The found heads
     */
    Collection<HeadData> getFoundHeads(String eventId);

    /**
     * Adds a head to the found heads
     *
     * @param eventId The event id
     * @param head    The head to add
     */
    void addFoundHead(String eventId, HeadData head);

    /**
     * Removes a head from the found heads
     *
     * @param eventId The event id
     * @param head    The head to remove
     */
    void removeFoundHead(String eventId, HeadData head);

    /**
     * Returns the head
     *
     * @param eventId The event id
     * @param headId  The head id
     * @return The head
     */
    HeadData getHead(String eventId, int headId);
}
