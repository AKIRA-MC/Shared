package fr.akiramc.shared.rank.role;

import fr.akiramc.shared.profile.modules.lootbox.LootBoxRarity;
import fr.akiramc.shared.util.chat.SharedColor;
import lombok.Getter;

@Getter
public enum LootBoxRole {
    /* Protagonistes */
    NARUTO("Naruto", SharedColor.GREEN),
    THORFINN("Thorfinn", SharedColor.GREEN),
    ICHIGO("Ichigo", SharedColor.GREEN),
    GOJO("Gojo", SharedColor.GREEN, LootBoxRarity.LEGENDARY, false),
    ERZA("Erza", SharedColor.GREEN, LootBoxRarity.RARE, false),
    L("L", SharedColor.GREEN),
    GUTS("Guts", SharedColor.GREEN),
    ESCANOR("Escanor", SharedColor.GREEN, LootBoxRarity.RARE, false),
    AKI("Aki", SharedColor.GREEN, LootBoxRarity.COMMON, false),
    ALL_MIGHT("All Might", SharedColor.GREEN),
    IPPO("Ippo", SharedColor.GREEN),
    YAMI("Yami", SharedColor.GREEN),
    HINATA("Hinata", SharedColor.GREEN),
    KILLUA("Killua", SharedColor.GREEN),
    SENKU("Senku", SharedColor.GREEN),
    AKAME("Akame", SharedColor.GREEN),
    LUFFY("Luffy", SharedColor.GREEN),
    MIYAMOTO("Miyamoto", SharedColor.GREEN),
    GYOMEI("Gyomei", SharedColor.GREEN),
    KUROKO("Kuroko", SharedColor.GREEN, LootBoxRarity.COMMON, false),
    JOTARO("Jotaro", SharedColor.GREEN, LootBoxRarity.COMMON, false),
    ZORO("Zoro", SharedColor.GREEN),
    LIVAI("Livai", SharedColor.GREEN, LootBoxRarity.LEGENDARY, false),
    FRIEREN("Frieren", SharedColor.GREEN, LootBoxRarity.LEGENDARY, false),
    EKKO("Ekko", SharedColor.GREEN),
    BAKUGO("Bakugo", SharedColor.GREEN, LootBoxRarity.RARE, false),
    REINHARD("Reinhard", SharedColor.GREEN, LootBoxRarity.RARE, false),
    SUNRAKU("Sunraku", SharedColor.GREEN, LootBoxRarity.RARE, false),
    DAVID("David", SharedColor.GREEN),
    LUXUS("Luxus", SharedColor.GREEN, LootBoxRarity.COMMON, false),

    /* Antagonistes */
    DIO("Dio", SharedColor.RED),
    ESDEATH("Esdeath", SharedColor.RED),
    TEACH("Teach", SharedColor.RED),
    MAKIMA("Makima", SharedColor.RED),
    KURORO_LUCIFER("Kuroro", SharedColor.RED, LootBoxRarity.RARE, false),
    MEWTWO("Mewtwo", SharedColor.RED),
    MUZAN("Muzan", SharedColor.RED),
    GREED("Greed", SharedColor.RED),
    ZELEF("Zelef", SharedColor.RED),
    ETO("Eto", SharedColor.RED),
    PAIN("Pain", SharedColor.RED, LootBoxRarity.LEGENDARY, false),
    RIBOKU("Riboku", SharedColor.RED),
    HADES("Hadès", SharedColor.RED),
    KENJAKU("Kenjaku", SharedColor.RED, LootBoxRarity.LEGENDARY, false),
    GRIMMJOW("Grimmjow", SharedColor.RED, LootBoxRarity.RARE, false),
    DIAVOLO("Diavolo", SharedColor.RED, LootBoxRarity.COMMON, false),
    YUJIRO("Yujiro", SharedColor.RED),
    DABI("Dabi", SharedColor.RED, LootBoxRarity.COMMON, false),
    BLACK_GOKU("Black Goku", SharedColor.RED, LootBoxRarity.RARE, false),
    KISAME("Kisame", SharedColor.RED, LootBoxRarity.COMMON, false),
    JINX("Jinx", SharedColor.RED),

    /* Divergents */
    LIGHT("Light", SharedColor.YELLOW),
    TOJI("Toji", SharedColor.YELLOW, LootBoxRarity.LEGENDARY, false),
    SHINICHI("Shinichi", SharedColor.YELLOW),
    ESTAROSSA("Estarossa", SharedColor.YELLOW, LootBoxRarity.RARE, false),
    LELOUCH("Lelouch", SharedColor.YELLOW),
    JOKER("Joker", SharedColor.YELLOW),
    ITACHI("Itachi", SharedColor.YELLOW, LootBoxRarity.COMMON, false),
    ICHIBE("Ichibe", SharedColor.YELLOW, LootBoxRarity.LEGENDARY, false),
    JIN("Jin", SharedColor.YELLOW),
    CID("Cid", SharedColor.YELLOW, LootBoxRarity.RARE, false),

    /* Duo */
    KANEKI("Kaneki", SharedColor.GOLD),
    TOUKA("Touka", SharedColor.GOLD),

    /* Duo 2 */
    SABER("Saber", SharedColor.GOLD, LootBoxRarity.RARE, false),
    EMIYA("Emiya", SharedColor.GOLD, LootBoxRarity.RARE, false),

    /* Solo */
    AIZEN("Aizen", SharedColor.GOLD, LootBoxRarity.LEGENDARY, false),
    SACHA("Sacha", SharedColor.GOLD),
    EREN("Eren", SharedColor.GOLD),
    SUKUNA("Sukuna", SharedColor.GOLD, LootBoxRarity.COMMON, false),
    HISOKA("Hisoka", SharedColor.GOLD),
    SUN_WUKONG("Sun Wukong", SharedColor.GOLD),
    SHANKS("Shanks", SharedColor.GOLD, LootBoxRarity.COMMON, false),
    JIN_WOO("Jin-Woo", SharedColor.GOLD, LootBoxRarity.LEGENDARY, false);

    private final String name;
    private final SharedColor color;
    private final LootBoxRarity rarity;
    private final boolean defaultUnlocked;

    LootBoxRole(String name, SharedColor color) {
        this.name = name;
        this.color = color;
        this.rarity = LootBoxRarity.COMMON;
        this.defaultUnlocked = true;
    }

    LootBoxRole(String name, SharedColor color, LootBoxRarity rarity, boolean defaultUnlocked) {
        this.name = name;
        this.color = color;
        this.rarity = rarity;
        this.defaultUnlocked = defaultUnlocked;
    }
}