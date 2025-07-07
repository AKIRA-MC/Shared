package fr.akiramc.shared.tickets.user;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ClientTicketUser implements TicketUser {
    private final long userId;
    private final String username;
    private final String nickname;
    private final UUID minecraftUuid;
    private final String minecraftUsername;
    private final String avatarUrl;
    private final String color;
}