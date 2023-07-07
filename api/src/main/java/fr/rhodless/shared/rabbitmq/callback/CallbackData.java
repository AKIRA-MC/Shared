package fr.rhodless.shared.rabbitmq.callback;

/**
 * @author Hugo
 */
public abstract class CallbackData {
    /**
     * Called when the callback is received.
     * @param data The data that was sent with the callback.
     */
    public abstract void onCallback(final String data);
}
