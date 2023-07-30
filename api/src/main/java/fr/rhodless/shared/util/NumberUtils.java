package fr.rhodless.shared.util;

public class NumberUtils {
    private static final char[] c = new char[]{'k', 'm', 'b', 't'};

    private static String coolFormat(double n, int iteration) {
        double d = ((double) (long) n / 100) / 10.0;
        boolean isRound = (d * 10) % 10 == 0;

        return d < 1000 ? (isRound || d > 9.99 ? (int) d * 10 / 10 : String.valueOf(d)) + String.valueOf(c[iteration]) : coolFormat(d, iteration + 1);
    }

    public static String coolFormat(double n) {
        String toReturn = coolFormat(n, 0);

        // 2 chars after the dot
        if (toReturn.contains(".")) {
            String afterDot = toReturn.substring(toReturn.indexOf(".") + 1);

            if (afterDot.length() > 3) {
                char lastChar = toReturn.charAt(toReturn.length() - 1);

                afterDot = afterDot.substring(0, 3);
                afterDot += lastChar;
            }

            toReturn = toReturn.substring(0, toReturn.indexOf(".") + 1) + afterDot;
        }

        return toReturn;    
    }
}
