package fr.akiramc.shared.tickets.user;

import java.util.UUID;

public interface TicketUser {
    long getUserId();

    String getUsername();

    String getNickname();

    UUID getMinecraftUuid();

    String getMinecraftUsername();

    String getAvatarUrl();

    String getColor();
}
