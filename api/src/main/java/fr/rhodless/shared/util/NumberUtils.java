package fr.rhodless.shared.util;

public class NumberUtils {
    private static final char[] c = new char[]{'k', 'm', 'b', 't'};

    private static String coolFormat(double n, int iteration) {
        double d = ((double) (long) n / 100) / 10.0;
        boolean isRound = (d * 10) % 10 == 0;

        return d < 1000 ? (isRound || d > 9.99 ? (int) d * 10 / 10 : String.valueOf(d)) + String.valueOf(c[iteration]) : coolFormat(d, iteration + 1);
    }

    public static String coolFormat(double n) {
        return coolFormat(n, 0);
    }
}
