package fr.akiramc.shared.protocol.discord;

public class Field {
    private final String name;
    private final String value;
    private final boolean inline;

    /**
     * @param name The name of the field
     * @param value The value of the field
     * @param inline If the field should be inline
     */
    public Field(String name, String value, boolean inline) {
        this.name = name;
        this.value = value;
        this.inline = inline;
    }

    /**
     * @return The name of the field
     */
    public String getName() {
        return name;
    }

    /**
     * @return The value of the field
     */
    public String getValue() {
        return value;
    }

    /**
     * @return If the field should be inline
     */
    public boolean isInline() {
        return inline;
    }
}