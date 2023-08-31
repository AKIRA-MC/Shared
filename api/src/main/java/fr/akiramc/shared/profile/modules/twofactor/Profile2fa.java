package fr.akiramc.shared.profile.modules.twofactor;

public interface Profile2fa {

    String getAllowedIp();

    void setAllowedIp(String allowedIp);

    boolean isEnabled();

    void setEnabled(boolean enabled);

    String getSecretKey();

    void setSecretKey(String secretKey);

}
