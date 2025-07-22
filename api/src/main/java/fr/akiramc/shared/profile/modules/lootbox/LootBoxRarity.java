package fr.akiramc.shared.profile.modules.lootbox;

import fr.akiramc.shared.util.chat.SharedColor;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LootBoxRarity {

    COMMON("Common", SharedColor.GREEN),
    RARE("Rare", SharedColor.BLUE),
    LEGENDARY("Legendary", SharedColor.GOLD),
    ;

    public static final LootBoxRarity DEFAULT = COMMON;

    private final String name;
    private final SharedColor color;



}
