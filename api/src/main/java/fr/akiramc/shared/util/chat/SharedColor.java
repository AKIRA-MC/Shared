package fr.akiramc.shared.util.chat;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Getter
@NoArgsConstructor
public class SharedColor implements DataSerializable {
    public static final SharedColor BLACK = new SharedColor('0', "black");
    public static final SharedColor DARK_BLUE = new SharedColor('1', "dark_blue");
    public static final SharedColor DARK_GREEN = new SharedColor('2', "dark_green");
    public static final SharedColor DARK_AQUA = new SharedColor('3', "dark_aqua");
    public static final SharedColor DARK_RED = new SharedColor('4', "dark_red");
    public static final SharedColor DARK_PURPLE = new SharedColor('5', "dark_purple");
    public static final SharedColor GOLD = new SharedColor('6', "gold");
    public static final SharedColor GRAY = new SharedColor('7', "gray");
    public static final SharedColor DARK_GRAY = new SharedColor('8', "dark_gray");
    public static final SharedColor BLUE = new SharedColor('9', "blue");
    public static final SharedColor GREEN = new SharedColor('a', "green");
    public static final SharedColor AQUA = new SharedColor('b', "aqua");
    public static final SharedColor RED = new SharedColor('c', "red");
    public static final SharedColor LIGHT_PURPLE = new SharedColor('d', "light_purple");
    public static final SharedColor YELLOW = new SharedColor('e', "yellow");
    public static final SharedColor WHITE = new SharedColor('f', "white");
    public static final SharedColor MAGIC = new SharedColor('k', "obfuscated");
    public static final SharedColor BOLD = new SharedColor('l', "bold");
    public static final SharedColor STRIKETHROUGH = new SharedColor('m', "strikethrough");
    public static final SharedColor UNDERLINE = new SharedColor('n', "underline");
    public static final SharedColor ITALIC = new SharedColor('o', "italic");
    public static final SharedColor RESET = new SharedColor('r', "reset");

    public static final Pattern STRIP_COLOR_PATTERN = Pattern.compile("(?i)" + '§' + "[0-9A-FK-OR]");
    private static final Map<Character, SharedColor> BY_CHAR = new HashMap<>();

    private char code;
    private String toString;
    private String name;

    public SharedColor(char code, String name) {
        this.code = code;
        this.name = name;
        this.toString = new String(new char[]{'§', code});
    }

    public String toString() {
        return this.toString;
    }

    public static String stripColor(String input) {
        return input == null ? null : STRIP_COLOR_PATTERN.matcher(input).replaceAll("");
    }

    public static String translateAlternateColorCodes(char altColorChar, String textToTranslate) {
        char[] b = textToTranslate.toCharArray();

        for (int i = 0; i < b.length - 1; ++i) {
            if (b[i] == altColorChar && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(b[i + 1]) > -1) {
                b[i] = 167;
                b[i + 1] = Character.toLowerCase(b[i + 1]);
            }
        }

        return new String(b);
    }

    public static SharedColor getByChar(char code) {
        return BY_CHAR.get(code);
    }

    @Override
    public void writeData(ObjectDataOutput out) throws IOException {
        out.writeChar(code);
        ObjectDataHelper.writeString(out, name);
    }

    @Override
    public void readData(ObjectDataInput in) throws IOException {
        this.code = in.readChar();
        this.name = ObjectDataHelper.readString(in);
        this.toString = new String(new char[]{'§', code});
    }

    // Implémentation des méthodes pour l'égalité
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SharedColor that = (SharedColor) o;
        return code == that.code;
    }

    @Override
    public int hashCode() {
        return Character.hashCode(code);
    }

    // Bloc d'initialisation statique pour remplir la map BY_CHAR
    static {
        register(BLACK);
        register(DARK_BLUE);
        register(DARK_GREEN);
        register(DARK_AQUA);
        register(DARK_RED);
        register(DARK_PURPLE);
        register(GOLD);
        register(GRAY);
        register(DARK_GRAY);
        register(BLUE);
        register(GREEN);
        register(AQUA);
        register(RED);
        register(LIGHT_PURPLE);
        register(YELLOW);
        register(WHITE);
        register(MAGIC);
        register(BOLD);
        register(STRIKETHROUGH);
        register(UNDERLINE);
        register(ITALIC);
        register(RESET);
    }

    private static void register(SharedColor color) {
        BY_CHAR.put(color.code, color);
    }

}