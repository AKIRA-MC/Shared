package fr.akiramc.shared.profile.modules.disguise;

import java.util.UUID;

public interface ProfileDisguise {
    /**
     * @return If the player is disguised
     */
    boolean isDisguised();

    /**
     * @param disguise If the player is disguised
     */
    void setDisguised(boolean disguise);

    /**
     * @return The name of the disguise
     */
    String getName();

    /**
     * @param name The name of the disguise
     */
    void setName(String name);

    /**
     * @return The unique id of the disguise
     */
    UUID getUniqueId();

    /**
     * @param uniqueId The unique id of the disguise
     */
    void setUniqueId(UUID uniqueId);

    /**
     * @return The skin texture value of the disguise
     */
    String getTextureValue();

    /**
     * @param textureValue The skin texture value of the disguise
     */
    void setTextureValue(String textureValue);

    /**
     * @return The skin texture signature of the disguise
     */
    String getTextureSignature();

    /**
     * @param textureSignature The skin texture signature of the disguise
     */
    void setTextureSignature(String textureSignature);

}
