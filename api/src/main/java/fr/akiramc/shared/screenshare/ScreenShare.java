package fr.akiramc.shared.screenshare;

import java.util.UUID;

public interface ScreenShare {
    UUID getPlayer();

    UUID getFrom();

    long getAddedAt();

    ScreenSharePriority getPriority();

    void setPriority(ScreenSharePriority priority);

    String getNote();

    void setNote(String note);
}
