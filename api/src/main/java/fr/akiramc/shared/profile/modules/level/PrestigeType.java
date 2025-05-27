package fr.akiramc.shared.profile.modules.level;

import fr.akiramc.shared.util.chat.SharedColor;

public enum PrestigeType {
    NONE(0, "", SharedColor.GRAY),
    ONE(1, "✰", SharedColor.WHITE),
    TWO(2, "⚓", SharedColor.DARK_BLUE),
    THREE(3, "✪", SharedColor.GOLD),
    FOUR(4, "✵", SharedColor.AQUA),
    FIVE(5, "❖", SharedColor.DARK_GREEN),
    SIX(6, "☢", SharedColor.YELLOW),
    SEVEN(7, "❁", SharedColor.LIGHT_PURPLE),
    EIGHT(8, "⚔", SharedColor.RED),
    NINE(9, "☣", SharedColor.DARK_RED),
    TEN(10, "⚜", SharedColor.DARK_PURPLE)

    ;
    private final int level;
    private final String symbol;
    private final SharedColor color;

    PrestigeType(int level, String symbol, SharedColor color) {
        this.level = level;
        this.symbol = symbol;
        this.color = color;
    }

    public int getLevel() {
        return level;
    }

    public String getSymbol() {
        return symbol;
    }

    public SharedColor getColor() {
        return color;
    }

    public static PrestigeType findByLevel(int prestigeLevel) {
        for (PrestigeType prestigeType : values()) {
            if (prestigeType.getLevel() == prestigeLevel) {
                return prestigeType;
            }
        }
        return NONE;
    }

    public static PrestigeType findBySymbole(String symbol) {
        for (PrestigeType prestigeType : values()) {
            if (prestigeType.getSymbol().equals(symbol)) {
                return prestigeType;
            }
        }
        return NONE;
    }

    public static PrestigeType findByByColor(SharedColor color) {
        for (PrestigeType prestigeType : values()) {
            if (prestigeType.getColor().equals(color)) {
                return prestigeType;
            }
        }
        return NONE;
    }
}
