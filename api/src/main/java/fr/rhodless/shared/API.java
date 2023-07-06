package fr.rhodless.shared;

import fr.rhodless.shared.profile.ProfileHandler;

import java.util.logging.Logger;

public class API {
    private static Implementation implementation;

    public static void setImplementation(Implementation implementation) {
        if (API.implementation != null) {
            throw new UnsupportedOperationException("API already initialized");
        }

        API.implementation = implementation;
    }

    public static Logger getLogger() {
        return implementation.getLogger();
    }

    public static ProfileHandler getProfileHandler() {
        return implementation.getProfileHandler();
    }

    public interface Implementation {
        Logger getLogger();

        ProfileHandler getProfileHandler();
    }
}
