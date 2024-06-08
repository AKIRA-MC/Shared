package fr.akiramc.shared.profile.modules.disguise;

import java.util.UUID;

/**
 * Represents the disguise of a profile
 */
public interface ProfileDisguise {
    /**
     * Returns if the player is disguised
     *
     * @return If the player is disguised
     */
    boolean isDisguised();

    /**
     * Sets if the player is disguised
     *
     * @param disguise If the player is disguised
     */
    void setDisguised(boolean disguise);

    /**
     * Returns the name of the disguise
     *
     * @return The name of the disguise
     */
    String getName();

    /**
     * Sets the name of the disguise
     *
     * @param name The name of the disguise
     */
    void setName(String name);

    /**
     * Returns the unique id of the disguise
     *
     * @return The unique id of the disguise
     */
    UUID getUniqueId();

    /**
     * Sets the unique id of the disguise
     *
     * @param uniqueId The unique id of the disguise
     */
    void setUniqueId(UUID uniqueId);

    /**
     * Returns the skin texture value of the disguise
     *
     * @return The skin texture value of the disguise
     */
    String getTextureValue();

    /**
     * Sets the skin texture value of the disguise
     *
     * @param textureValue The skin texture value of the disguise
     */
    void setTextureValue(String textureValue);

    /**
     * Returns the skin texture signature of the disguise
     *
     * @return The skin texture signature of the disguise
     */
    String getTextureSignature();

    /**
     * Sets the skin texture signature of the disguise
     *
     * @param textureSignature The skin texture signature of the disguise
     */
    void setTextureSignature(String textureSignature);

}
