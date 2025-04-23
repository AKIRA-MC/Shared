package fr.akiramc.shared.screenshare;

import java.util.UUID;

public interface ScreenShare {
    UUID getPlayer();

    UUID getFrom();

    long getAddedAt();
}
