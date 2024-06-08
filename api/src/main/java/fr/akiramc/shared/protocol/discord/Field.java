package fr.akiramc.shared.protocol.discord;

/**
 * Class for the field of a discord message
 */
public class Field {
    private final String name;
    private final String value;
    private final boolean inline;

    /**
     * @param name   The name of the field
     * @param value  The value of the field
     * @param inline If the field should be inline
     */
    public Field(String name, String value, boolean inline) {
        this.name = name;
        this.value = value;
        this.inline = inline;
    }

    /**
     * Returns the name of the field
     *
     * @return The name of the field
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the value of the field
     *
     * @return The value of the field
     */
    public String getValue() {
        return value;
    }

    /**
     * Returns if the field should be inline
     *
     * @return If the field should be inline
     */
    public boolean isInline() {
        return inline;
    }
}