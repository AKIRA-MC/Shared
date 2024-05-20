package fr.akiramc.shared.profile.modules.disguise;

import java.util.UUID;

public interface ProfileDisguise {
    boolean isDisguised();

    void setDisguised(boolean disguise);

    String getName();

    void setName(String name);

    UUID getUniqueId();

    void setUniqueId(UUID uniqueId);

    String getTextureValue();

    void setTextureValue(String textureValue);

    String getTextureSignature();

    void setTextureSignature(String textureSignature);

}
