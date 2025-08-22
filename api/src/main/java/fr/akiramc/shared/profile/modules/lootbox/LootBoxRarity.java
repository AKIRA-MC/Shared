package fr.akiramc.shared.profile.modules.lootbox;

import fr.akiramc.shared.util.chat.SharedColor;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LootBoxRarity {

    COMMON("Classic", SharedColor.GREEN),
    RARE("Épique", SharedColor.DARK_PURPLE),
    LEGENDARY("Légendaire", SharedColor.GOLD),
    ;

    public static final LootBoxRarity DEFAULT = COMMON;

    private final String name;
    private final SharedColor color;



}
