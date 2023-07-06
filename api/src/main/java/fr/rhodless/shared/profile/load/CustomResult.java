package fr.rhodless.shared.profile.load;

import fr.rhodless.shared.profile.Profile;

import java.util.function.Consumer;

public class CustomResult<T> {
    private Consumer<T> success;
    private Consumer<Exception> failure;

    public CustomResult whenLoaded(Consumer<T> success) {
        this.success = success;
        return this;
    }

    public CustomResult whenFailed(Consumer<Exception> failure) {
        this.failure = failure;
        return this;
    }

    public Consumer<T> getSuccess() {
        return success;
    }

    public Consumer<Exception> getFailure() {
        return failure;
    }
}
