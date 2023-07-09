package fr.rhodless.shared.profile.load;

import fr.rhodless.shared.profile.Profile;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ProfileResult {
    private Consumer<Profile> success;
    private Consumer<Exception> failure;

    public ProfileResult() {
        success = profile -> {};
        failure = exception -> {};
    }

    public ProfileResult whenLoaded(Consumer<Profile> success) {
        this.success = success;
        return this;
    }

    public ProfileResult whenFailed(Consumer<Exception> failure) {
        this.failure = failure;
        return this;
    }

    public Consumer<Profile> getSuccess() {
        return success;
    }

    public Consumer<Exception> getFailure() {
        return failure;
    }
}
