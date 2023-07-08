package fr.rhodless.shared;

import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import fr.rhodless.shared.profile.ProfileHandler;
import fr.rhodless.shared.rabbitmq.ProtocolHandler;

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

    public static ProtocolHandler getProtocolHandler() {
        return implementation.getProtocolHandler();
    }

    public static ListeningScheduledExecutorService getExecutorService() {
        return implementation.getExecutorService();
    }

    public interface Implementation {
        Logger getLogger();

        ProfileHandler getProfileHandler();

        ProtocolHandler getProtocolHandler();

        ListeningScheduledExecutorService getExecutorService();
    }
}
