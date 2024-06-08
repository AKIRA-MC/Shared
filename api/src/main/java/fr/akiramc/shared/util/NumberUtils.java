package fr.akiramc.shared.util;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Map;
import java.util.TreeMap;

/**
 * Utility class for number formatting.
 */
public class NumberUtils {
    private static final DecimalFormat NORMAL_FORMAT = new DecimalFormat("###.##");
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("###.##");

    private static final TreeMap<Long, String> SUFFIXES = new TreeMap<>();

    static {
        DECIMAL_FORMAT.setDecimalSeparatorAlwaysShown(true);
        DECIMAL_FORMAT.setMinimumFractionDigits(1);

        SUFFIXES.put(1_000L, "k");
        SUFFIXES.put(1_000_000L, "M");
        SUFFIXES.put(1_000_000_000L, "B");
        SUFFIXES.put(1_000_000_000_000L, "T");
        SUFFIXES.put(1_000_000_000_000_000L, "QD");
        SUFFIXES.put(1_000_000_000_000_000_000L, "QN");
    }

    public static String coolFormat(long n) {
        return format(n);
    }

    public static String format(double number) {
        return format(number, false);
    }

    public static String format(long number) {
        return format(number, false);
    }

    public static String format(long number, boolean force) {
        if (number == Long.MIN_VALUE) {
            return format(Long.MIN_VALUE + 1, force);
        }

        if (number < 0) {
            return "-" + format(-number, force);
        }

        if (number < 1_000) {
            return Long.toString(number);
        }

        if (!force && number < 1_000_000) {
            return NumberFormat.getInstance().format(number);
        }

        Map.Entry<Long, String> e = SUFFIXES.floorEntry(number);

        Long divideBy = e.getKey();
        String suffix = e.getValue();

        return NORMAL_FORMAT.format(number / (divideBy / 10)) + suffix;
    }

    public static String format(double number, boolean force) {
        if (number == Double.MIN_VALUE) {
            return format(Double.MIN_VALUE + 1, force);
        }

        if (number < 0) {
            return "-" + format(-number, force);
        }

        if (number < 1_000) {
            return Double.toString(number);
        }

        if (!force && number < 1_000_000) {
            return NumberFormat.getInstance().format(number);
        }

        Map.Entry<Long, String> e = SUFFIXES.floorEntry((long) number);

        Long divideBy = e.getKey();
        String suffix = e.getValue();

        return NORMAL_FORMAT.format(number / (divideBy / 10.0)) + suffix;
    }
}
