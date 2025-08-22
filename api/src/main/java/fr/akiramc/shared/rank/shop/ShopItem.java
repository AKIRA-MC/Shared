package fr.akiramc.shared.rank.shop;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ShopItem {
    /* Coins Packages */

    COINS_1(6996355, "§e§l2 500 Coins ⛁"),
    COINS_2(6996356, "§e§l5 000 Coins ⛁"),
    COINS_3(6996357, "§e§l10 000 Coins ⛁"),
    COINS_4(6996358, "§e§l25 000 Coins ⛁"),
    COINS_5(6996359, "§e§l50 000 Coins ⛁"),
    COINS_6(6996361, "§e§l100 000 Coins ⛁"),

    /* Practice Ranks and Packages */

    // Practice 30 days
    PRACTICE_LITE(6994628, "§e§lPractice Lite §7(30 days"),
    PRACTICE_PRIME(6994629, "§6§lPractice Prime §7(30 days"),

    // Practice 90 days
    PRACTICE_LITE_90(6997062, "§e§lPractice Lite §7(90 days"),
    PRACTICE_PRIME_90(6997063, "§6§lPractice Prime §7(90 days"),

    // Practice 6 months
    PRACTICE_LITE_180(6997064, "§e§lPractice Lite §7(180 days"),
    PRACTICE_PRIME_180(6997065, "§6§lPractice Prime §7(180 days"),

    // Practice 1 year
    PRACTICE_LITE_365(6997066, "§e§lPractice Lite §7(365 days"),
    PRACTICE_PRIME_365(6997067, "§6§lPractice Prime §7(365 days"),

    /* UHC Ranks Packages */

    // UHC 30 days
    UHC_HEIAN(6994509, "§a§lHeian §7(30 days"),
    UHC_MEIJI(6994510, "§b§lMeiji §7(30 days"),
    UHC_EDO(6994511, "§d§lEdo §7(30 days"),

    // UHC 90 days
    UHC_HEIAN_90(6996786, "§a§lHeian §7(90 days"),
    UHC_MEIJI_90(6996788, "§b§lMeiji §7(90 days"),
    UHC_EDO_90(6996787, "§d§lEdo §7(90 days"),

    // UHC 6 months
    UHC_HEIAN_180(6996790, "§a§lHeian §7(180 days"),
    UHC_MEIJI_180(6996792, "§b§lMeiji §7(180 days"),
    UHC_EDO_180(6996795, "§d§lEdo §7(180 days"),

    // UHC 1 year
    UHC_HEIAN_365(6996797, "§a§lHeian §7(365 days"),
    UHC_MEIJI_365(6996796, "§b§lMeiji §7(365 days"),
    UHC_EDO_365(6996799, "§d§lEdo §7(365 days"),

    /* UHC Lootboxes */

    // Classic Lootboxes
    CLASSIC_1(6997081, "§a§lClassic Lootbox §7(1x)"),
    CLASSIC_3(6997082, "§a§lClassic Lootbox §7(3x)"),
    CLASSIC_5(6997083, "§a§lClassic Lootbox §7(5x)"),
    CLASSIC_10(6997084, "§a§lClassic Lootbox §7(10x)"),

    // Epic Lootboxes
    EPIC_1(6997085, "§5§lEpic Lootbox §7(1x)"),
    EPIC_3(6997086, "§5§lEpic Lootbox §7(3x)"),
    EPIC_5(6997087, "§5§lEpic Lootbox §7(5x)"),
    EPIC_10(6997088, "§5§lEpic Lootbox §7(10x)"),

    // Legendary Lootboxes
    LEGENDARY_1(6997089, "§6§lLegendary Lootbox §7(1x)"),
    LEGENDARY_3(6997090, "§6§lLegendary Lootbox §7(3x)"),
    LEGENDARY_5(6997091, "§6§lLegendary Lootbox §7(5x)"),
    LEGENDARY_10(6997092, "§6§lLegendary Lootbox §7(10x)")

    ;

    private final int packageId;
    private final String name;
}
