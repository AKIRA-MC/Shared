package fr.akiramc.shared.rank.shop;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.lootbox.ClientLootBox;
import fr.akiramc.shared.profile.modules.lootbox.LootBoxRarity;
import fr.akiramc.shared.profile.modules.lootbox.LootBoxType;
import fr.akiramc.shared.profile.modules.rank.ClientProfileGrant;
import fr.akiramc.shared.rank.Rank;
import fr.akiramc.shared.util.TimeUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;
import java.util.function.Consumer;

@Getter
@RequiredArgsConstructor
public enum ShopReward {
    // Coins
    COINS_1(ShopItem.COINS_1, profile -> addCoins(profile, 2500)),
    COINS_2(ShopItem.COINS_2, profile -> addCoins(profile, 5000)),
    COINS_3(ShopItem.COINS_3, profile -> addCoins(profile, 10000)),
    COINS_4(ShopItem.COINS_4, profile -> addCoins(profile, 25000)),
    COINS_5(ShopItem.COINS_5, profile -> addCoins(profile, 50000)),
    COINS_6(ShopItem.COINS_6, profile -> addCoins(profile, 100000)),

    // Practice 30 days
    PRACTICE_LITE(ShopItem.PRACTICE_LITE, profile -> addGrant(profile, getLiteRank(), "30d")),
    PRACTICE_PRIME(ShopItem.PRACTICE_PRIME, profile -> addGrant(profile, getPrimeRank(), "30d")),

    // Practice 90 days
    PRACTICE_LITE_90(ShopItem.PRACTICE_LITE_90, profile -> addGrant(profile, getLiteRank(), "90d")),
    PRACTICE_PRIME_90(ShopItem.PRACTICE_PRIME_90, profile -> addGrant(profile, getPrimeRank(), "90d")),

    // Practice 6 months
    PRACTICE_LITE_180(ShopItem.PRACTICE_LITE_180, profile -> addGrant(profile, getLiteRank(), "180d")),
    PRACTICE_PRIME_180(ShopItem.PRACTICE_PRIME_180, profile -> addGrant(profile, getPrimeRank(), "180d")),

    // Practice 1 year
    PRACTICE_LITE_365(ShopItem.PRACTICE_LITE_365, profile -> addGrant(profile, getLiteRank(), "365d")),
    PRACTICE_PRIME_365(ShopItem.PRACTICE_PRIME_365, profile -> addGrant(profile, getPrimeRank(), "365d")),

    // UHC 30 days
    UHC_HEIAN(ShopItem.UHC_HEIAN, profile -> {
        addGrant(profile, getHeianRank(), "30d");
        addHosts(profile, 3);
        addRandomLootBox(profile, 1);
    }),
    UHC_MEIJI(ShopItem.UHC_MEIJI, profile -> {
        addGrant(profile, getMeijiRank(), "30d");
        addHosts(profile, 15);
        addRandomLootBox(profile, 5);
        addGrant(profile, getLiteRank(), "30d");
    }),
    UHC_EDO(ShopItem.UHC_EDO, profile -> {
        addGrant(profile, getEdoRank(), "30d");
        addRandomLootBox(profile, 10);
        addGrant(profile, getPrimeRank(), "30d");
    }),

    // UHC 90 days
    UHC_HEIAN_90(ShopItem.UHC_HEIAN_90, profile -> {
        addGrant(profile, getHeianRank(), "90d");
        addHosts(profile, 9);
        addRandomLootBox(profile, 3);
    }),
    UHC_MEIJI_90(ShopItem.UHC_MEIJI_90, profile -> {
        addGrant(profile, getMeijiRank(), "90d");
        addHosts(profile, 45);
        addRandomLootBox(profile, 15);
        addGrant(profile, getLiteRank(), "90d");
    }),
    UHC_EDO_90(ShopItem.UHC_EDO_90, profile -> {
        addGrant(profile, getEdoRank(), "90d");
        addRandomLootBox(profile, 30);
        addGrant(profile, getPrimeRank(), "90d");
    }),

    // UHC 6 months
    UHC_HEIAN_180(ShopItem.UHC_HEIAN_180, profile -> {
        addGrant(profile, getHeianRank(), "180d");
        addHosts(profile, 18);
        addRandomLootBox(profile, 6);
    }),
    UHC_MEIJI_180(ShopItem.UHC_MEIJI_180, profile -> {
        addGrant(profile, getMeijiRank(), "180d");
        addHosts(profile, 90);
        addRandomLootBox(profile, 30);
        addGrant(profile, getLiteRank(), "180d");
    }),
    UHC_EDO_180(ShopItem.UHC_EDO_180, profile -> {
        addGrant(profile, getEdoRank(), "180d");
        addRandomLootBox(profile, 60);
        addGrant(profile, getPrimeRank(), "180d");
    }),

    // UHC 1 year
    UHC_HEIAN_365(ShopItem.UHC_HEIAN_365, profile -> {
        addGrant(profile, getHeianRank(), "365d");
        addHosts(profile, 36);
        addRandomLootBox(profile, 12);
    }),
    UHC_MEIJI_365(ShopItem.UHC_MEIJI_365, profile -> {
        addGrant(profile, getMeijiRank(), "365d");
        addHosts(profile, 180);
        addRandomLootBox(profile, 60);
        addGrant(profile, getLiteRank(), "365d");
    }),
    UHC_EDO_365(ShopItem.UHC_EDO_365, profile -> {
        addGrant(profile, getEdoRank(), "365d");
        addRandomLootBox(profile, 120);
        addGrant(profile, getPrimeRank(), "365d");
    }),

    // UHC Lootboxes
    CLASSIC_1(ShopItem.CLASSIC_1, profile -> addLootBox(profile, LootBoxRarity.COMMON, 1)),
    CLASSIC_3(ShopItem.CLASSIC_3, profile -> addLootBox(profile, LootBoxRarity.COMMON, 3)),
    CLASSIC_5(ShopItem.CLASSIC_5, profile -> addLootBox(profile, LootBoxRarity.COMMON, 5)),
    CLASSIC_10(ShopItem.CLASSIC_10, profile -> addLootBox(profile, LootBoxRarity.COMMON, 10)),

    EPIC_1(ShopItem.EPIC_1, profile -> addLootBox(profile, LootBoxRarity.RARE, 1)),
    EPIC_3(ShopItem.EPIC_3, profile -> addLootBox(profile, LootBoxRarity.RARE, 3)),
    EPIC_5(ShopItem.EPIC_5, profile -> addLootBox(profile, LootBoxRarity.RARE, 5)),
    EPIC_10(ShopItem.EPIC_10, profile -> addLootBox(profile, LootBoxRarity.RARE, 10)),

    LEGENDARY_1(ShopItem.LEGENDARY_1, profile -> addLootBox(profile, LootBoxRarity.LEGENDARY, 1)),
    LEGENDARY_3(ShopItem.LEGENDARY_3, profile -> addLootBox(profile, LootBoxRarity.LEGENDARY, 3)),
    LEGENDARY_5(ShopItem.LEGENDARY_5, profile -> addLootBox(profile, LootBoxRarity.LEGENDARY, 5)),
    LEGENDARY_10(ShopItem.LEGENDARY_10, profile -> addLootBox(profile, LootBoxRarity.LEGENDARY, 10))

    ;

    private final ShopItem shopItem;
    private final Consumer<Profile> action;

    private static void addHosts(Profile profile, int amount) {
        profile.setHosts(profile.getHosts() + amount);
    }

    private static void addLootBox(Profile profile, LootBoxRarity rarity, int amount) {
        for (int i = 0; i < amount; i++) {
            profile.getLootBoxes().addLootBox(new ClientLootBox(LootBoxType.UHC, rarity));
        }
    }

    private static void addRandomLootBox(Profile profile, int amount) {
        for (int i = 0; i < amount; i++) {
            double rand = Math.random();
            LootBoxRarity rarity;
            if (rand < 0.6) {
                rarity = LootBoxRarity.COMMON;
            } else if (rand < 0.9) {
                rarity = LootBoxRarity.RARE;
            } else {
                rarity = LootBoxRarity.LEGENDARY;
            }

            profile.getLootBoxes().addLootBox(new ClientLootBox(LootBoxType.UHC, rarity));
        }
    }

    private static void addCoins(Profile profile, int amount) {
        profile.getCoins().addCoins(amount, false);
    }

    private static void addGrant(Profile profile, Rank rank, String durationStr) {
        long duration = TimeUtil.getDuration(durationStr);
        profile.getRanks().addGrant(new ClientProfileGrant(rank.getId(), duration, new UUID(0, 0), "Shop Purchase"));
    }

    private static Rank getLiteRank() {
        return API.getRankHandler().getRank("lite");
    }

    private static Rank getPrimeRank() {
        return API.getRankHandler().getRank("prime");
    }

    private static Rank getHeianRank() {
        return API.getRankHandler().getRank("heian");
    }

    private static Rank getMeijiRank() {
        return API.getRankHandler().getRank("meiji");
    }

    private static Rank getEdoRank() {
        return API.getRankHandler().getRank("edo");
    }

    public static ShopReward getByShopItem(ShopItem shopItem) {
        for (ShopReward reward : values()) {
            if (reward.getShopItem() == shopItem) {
                return reward;
            }
        }
        return null;
    }
}
