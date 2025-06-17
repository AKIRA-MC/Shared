package fr.akiramc.shared.util;

import org.apache.commons.lang3.time.DurationFormatUtils;
import org.apache.commons.lang3.tuple.Pair;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/**
 * This class contains utility methods for time.
 */
public class TimeUtil {
    public static final Calendar CALENDAR = GregorianCalendar.getInstance();
    public static final long PERMANENT = -1;
    public static final TimeZone TIME_ZONE = TimeZone.getTimeZone("Europe/Paris");
    public static final SimpleDateFormat FORMAT = new SimpleDateFormat("MMM dd, yyyy 'at' HH:mm");
    public static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");
    public static final ThreadLocal<DecimalFormat> SECONDS = ThreadLocal.withInitial(() -> new DecimalFormat("0.#"));
    public static final ThreadLocal<DecimalFormat> TRAILING = ThreadLocal.withInitial(() -> new DecimalFormat("0"));

    static {
        CALENDAR.setTimeZone(TIME_ZONE);
        FORMAT.setTimeZone(TIME_ZONE);
        TIME_FORMAT.setTimeZone(TIME_ZONE);
    }

    private static String formatDuration(long input) {
        return DurationFormatUtils.formatDurationWords(input, true, true);
    }

    public static String formatDate(long value) {
        return FORMAT.format(new Date(value));
    }

    public static String getDuration(long input) {
        if (input == -2) {
            return "§cIndéterminé";
        }

        return input == PERMANENT ? "Permanent" : formatDuration(input);
    }

    public static long getDuration(String input) {
        if (Character.isLetter(input.charAt(0))) {
            return PERMANENT;
        }

        long result = 0L;

        StringBuilder number = new StringBuilder();

        for (int i = 0; i < input.length(); ++i) {
            char c = input.charAt(i);

            if (Character.isDigit(c)) {
                number.append(c);
            } else {
                String str = number.toString();

                if (Character.isLetter(c) && !str.isEmpty()) {
                    result += convert(Integer.parseInt(str), c);
                    number = new StringBuilder();
                }
            }
        }

        return result;
    }

    static long convert(int value, char charType) {
        return switch (charType) {
            case 'y' -> value * TimeUnit.DAYS.toMillis(365L);
            case 'M' -> value * TimeUnit.DAYS.toMillis(30L);
            case 'w' -> value * TimeUnit.DAYS.toMillis(7L);
            case 'd' -> value * TimeUnit.DAYS.toMillis(1L);
            case 'h' -> value * TimeUnit.HOURS.toMillis(1L);
            case 'm' -> value * TimeUnit.MINUTES.toMillis(1L);
            case 's' -> value * TimeUnit.SECONDS.toMillis(1L);
            default -> -1L;
        };
    }

    public static String niceTime(int i) {
        int r = i * 1000;
        int sec = r / 1000 % 60;
        int min = r / 60000 % 60;
        int h = r / 3600000 % 24;
        return (h > 0 ? (h < 10 ? "0" : "") + h + ":" : "") + (min < 10 ? "0" + min : min) + ":" + (sec < 10 ? "0" + sec : sec);
    }

    public static String niceTime(long i) {
        long sec = i / 1000 % 60;
        long min = i / 60000 % 60;
        long h = i / 3600000 % 24;
        return (h > 0 ? (h < 10 ? "0" : "") + h + ":" : "") + (min < 10 ? "0" + min : min) + ":" + (sec < 10 ? "0" + sec : sec);
    }

    public static String niceTimeOM(long i) {
        i *= 1000;

        long sec = i / 1000 % 60;
        long min = i / 60000 % 60;
        long h = (i / 3600000 % 24) * 60;
        min += h;
        return (min < 10 ? "0" + min : min) + ":" + (sec < 10 ? "0" + sec : sec);
    }

    public static String niceTime(long millis, boolean milliseconds) {
        return niceTime(millis, milliseconds, true);
    }

    public static String niceTime(long duration, boolean milliseconds, boolean trail) {
        return milliseconds && duration < TimeUnit.MINUTES.toMillis(1) ? (trail ? TRAILING : SECONDS).get()
                .format((double) duration * 0.001) + 's' : DurationFormatUtils.formatDuration(duration,
                (duration >= TimeUnit.HOURS.toMillis(1) ? "HH:" : "") + "mm:ss");
    }

    public static String formatSimplifiedDateDiff(long date) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTimeInMillis(date);

        return formatSimplifiedDateDiff(new GregorianCalendar(), calendar);
    }

    public static String formatSimplifiedDateDiff(Calendar fromDate, Calendar toDate) {
        boolean future = false;

        if (toDate.equals(fromDate)) {
            return "now";
        }

        if (toDate.after(fromDate)) {
            future = true;
        }

        StringBuilder sb = new StringBuilder();
        int[] types = new int[]{1, 2, 5, 11, 12, 13};
        String[] names = new String[]{"y", "y", "m", "m", "d", "d", "h", "h", "m", "m", "s", "s"};
        int accuracy = 0;

        for (int i = 0; i < types.length && accuracy <= 2; ++i) {
            int diff = dateDiff(types[i], fromDate, toDate, future);

            if (diff <= 0) {
                continue;
            }

            ++accuracy;
            sb.append(diff).append(names[i * 2 + (diff > 1 ? 1 : 0)]);
        }

        return sb.length() == 0 ? "now" : sb.toString().trim();
    }

    static int dateDiff(int type, Calendar fromDate, Calendar toDate, boolean future) {
        int diff = 0;
        long savedDate = fromDate.getTimeInMillis();

        while (future && !fromDate.after(toDate) || !future && !fromDate.before(toDate)) {
            savedDate = fromDate.getTimeInMillis();

            fromDate.add(type, future ? 1 : -1);

            ++diff;
        }

        fromDate.setTimeInMillis(savedDate);
        return --diff;
    }

    public static String millisToRoundedTime(long millis) {
        ++millis;
        long seconds = millis / 1000L;
        long minutes = seconds / 60L;
        long hours = minutes / 60L;
        long days = hours / 24L;
        long weeks = days / 7L;
        long months = weeks / 4L;
        long years = months / 12L;
        if (years > 0L) {
            return years + " année" + (years == 1L ? "" : "s");
        } else if (months > 0L) {
            return months + " mois";
        } else if (weeks > 0L) {
            return weeks + " semaine" + (weeks == 1L ? "" : "s");
        } else if (days > 0L) {
            return days + " jour" + (days == 1L ? "" : "s");
        } else if (hours > 0L) {
            return hours + " heure" + (hours == 1L ? "" : "s");
        } else {
            return minutes > 0L ? minutes + " minute" + (minutes == 1L ? "" : "s") : seconds + " seconde" + (seconds == 1L ? "" : "s");
        }
    }

    public static String formatTimeWithMillis(long millis) {
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millis);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(minutes);
        long millisecs = millis - TimeUnit.MINUTES.toMillis(minutes) - TimeUnit.SECONDS.toMillis(seconds);

        return String.format("%d:%02d.%01d", minutes, seconds, millisecs / 100);
    }

    public static String getReallyNiceTime(long duration) {
        if (duration == -2) {
            return "Indéterminé";
        } else if (duration == -1) {
            return "Permanent";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        return (days > 0 ? (days + " jour(s) ") : "") + (hours % 24 > 0 ? (hours % 24 + " heure(s) ") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + " minute(s) ") : "") + (seconds % 60 > 0 ? (seconds % 60 + " seconde(s)") : "");
    }

    public static String getReallyNiceTime2(long duration) {
        if (duration == -2) {
            return "Indéterminé";
        } else if (duration == -1) {
            return "Permanent";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        return (days > 0 ? (days + "j ") : "") + (hours % 24 > 0 ? (hours % 24 + "h ") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + "m ") : "") + (seconds % 60 > 0 ? (seconds % 60 + "s ") : "");
    }

    public static String getReallyNiceTimeNoSec(long duration) {
        if (duration == -2) {
            return "Indéterminé";
        } else if (duration == -1) {
            return "Permanent";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        return (days > 0 ? (days + "j ") : "") + (hours % 24 > 0 ? (hours % 24 + "h ") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + "m ") : "");
    }

    public static String compactedDuration(long duration) {
        if (duration == -2) {
            return "Indéterminé";
        } else if (duration == -1) {
            return "Permanent";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        String toReturn = (days > 0 ? (days + "j ") : "") + (hours % 24 > 0 ? (hours % 24 + "h ") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + "m ") : "") + (seconds % 60 > 0 ? (seconds % 60 + "s ") : "");

        // Remove last space
        if (!toReturn.isEmpty()) {
            toReturn = toReturn.substring(0, toReturn.length() - 1);
        }

        return toReturn;
    }

    public static String compactedDurationEnglish(long duration) {
        if (duration == -2) {
            return "unknown";
        } else if (duration == -1) {
            return "perm";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        String toReturn = (days > 0 ? (days + "d ") : "") + (hours % 24 > 0 ? (hours % 24 + "h ") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + "m ") : "") + (seconds % 60 > 0 ? (seconds % 60 + "s ") : "");

        // Remove last space
        if (!toReturn.isEmpty()) {
            toReturn = toReturn.substring(0, toReturn.length() - 1);
        }

        return toReturn;
    }

    public static String formattedDuration(long duration) {
        if (duration == -2) {
            return "Indéterminé";
        } else if (duration == -1) {
            return "Permanent";
        }

        long seconds = duration / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        return (days > 0 ? (days + "d") : "") + (hours % 24 > 0 ? (hours % 24 + "h") : "") +
                (minutes % 60 > 0 ? (minutes % 60 + "m") : "") + (seconds % 60 > 0 ? (seconds % 60 + "s") : "");
    }

    public static String millisToSmallRoundedTime(long millis) {
        ++millis;

        long seconds = millis / 1000L;
        long minutes = seconds / 60L;
        long hours = minutes / 60L;
        long days = hours / 24L;
        long weeks = days / 7L;
        long months = weeks / 4L;
        long years = months / 12L;
        if (years > 0L) {
            return years + "y";
        } else if (months > 0L) {
            return months + "M";
        } else if (weeks > 0L) {
            return weeks + "w";
        } else if (days > 0L) {
            return days + "d";
        } else if (hours > 0L) {
            return hours + "h";
        } else {
            return minutes > 0L ? minutes + "m" : seconds + "s";
        }
    }

    public static Pair<Integer, Month> convertMillisToDateParts(long millis) {
        LocalDateTime dateTime = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(millis),
                TIME_ZONE.toZoneId()
        );

        int dayOfMonth = dateTime.getDayOfMonth();
        Month month = dateTime.getMonth();

        return Pair.of(dayOfMonth, month);
    }
}
