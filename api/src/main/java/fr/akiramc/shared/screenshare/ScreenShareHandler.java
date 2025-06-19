package fr.akiramc.shared.screenshare;

import java.util.Collection;
import java.util.UUID;

public interface ScreenShareHandler {
    void addScreenShare(UUID player, UUID from, ScreenSharePriority priority);

    void saveScreenShare(ScreenShare screenShare);

    void removeScreenShare(ScreenShare screenShare);

    Collection<ScreenShare> getScreenShares();

    ScreenShare getScreenShare(UUID player);
}
