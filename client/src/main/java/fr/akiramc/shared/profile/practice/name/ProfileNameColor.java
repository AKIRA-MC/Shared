package fr.akiramc.shared.profile.practice.name;

import fr.akiramc.shared.util.chat.SharedColor;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ProfileNameColor {
    private final UUID uniqueId;
    private final SharedColor color;
}
