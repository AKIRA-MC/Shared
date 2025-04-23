package fr.akiramc.shared.profile.practice;

import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.item.type.ItemTypes;
import fr.akiramc.shared.util.chat.SharedColor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum EloRank {
    SILVER(Integer.MIN_VALUE, 1499, SharedColor.GRAY, SharedColor.DARK_GRAY, "Silver", null),
    GOLD(1500, 1599, SharedColor.GOLD, SharedColor.GOLD, "Gold", ItemStack.builder().type(ItemTypes.GOLD_INGOT).build()),
    PLATINIUM(1600, 1699, SharedColor.WHITE, SharedColor.GRAY, "Platinium", ItemStack.builder().type(ItemTypes.IRON_INGOT).build()),
    EMERALD(1700, 1799, SharedColor.GREEN, SharedColor.DARK_GREEN, "Emerald", ItemStack.builder().type(ItemTypes.EMERALD).build()),
    SAPPHIRE(1800, 1899, SharedColor.BLUE, SharedColor.DARK_BLUE, "Sapphire", ItemStack.builder().type(ItemTypes.LAPIS_LAZULI).build()),
    DIAMOND(1900, 1999, SharedColor.AQUA, SharedColor.BLUE, "Diamond", ItemStack.builder().type(ItemTypes.DIAMOND).build()),
    MASTER(2000, 2099, SharedColor.DARK_PURPLE, SharedColor.DARK_PURPLE, "Master", ItemStack.builder().type(ItemTypes.GOLDEN_APPLE).build()),
    GRANDMASTER(2100, 2199, SharedColor.RED, SharedColor.DARK_RED, "Grandmaster", ItemStack.builder().type(ItemTypes.RED_DYE).build()),
    CHALLENGER(2200, Integer.MAX_VALUE, SharedColor.DARK_RED, SharedColor.DARK_RED, "Challenger", ItemStack.builder().type(ItemTypes.NETHER_STAR).build());

    private final int minElo;
    private final int maxElo;
    private final SharedColor color;
    private final SharedColor darkColor;
    private final String name;
    private final ItemStack itemStack;

    public static EloRank getRank(int elo) {
        EloRank rank = null;
        for (EloRank eloRank : values()) {
            if (elo >= eloRank.getMinElo() && elo <= eloRank.getMaxElo()) {
                rank = eloRank;
            }
        }
        return rank;
    }

    public String getFullName() {
        return this.color + this.name;
    }
}
