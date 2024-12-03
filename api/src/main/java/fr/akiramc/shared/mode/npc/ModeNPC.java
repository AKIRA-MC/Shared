package fr.akiramc.shared.mode.npc;

public interface ModeNPC {
    boolean isEnable();

    void setEnable(boolean enable);

    double getX();

    void setX(double x);

    double getY();

    void setY(double y);

    double getZ();

    void setZ(double z);

    float getYaw();

    void setYaw(float yaw);

    float getPitch();

    void setPitch(float pitch);

    String getTextureValue();

    void setTextureValue(String textureValue);

    String getTextureSignature();

    void setTextureSignature(String textureSignature);
}
