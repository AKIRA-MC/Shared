package fr.akiramc.shared.profile.modules.data;

public interface ProfileRawData {
    boolean exists(String key);

    void set(String key, String value);

    void remove(String key);

    String get(String key);
}
