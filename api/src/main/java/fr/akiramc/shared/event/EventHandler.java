package fr.akiramc.shared.event;

public interface EventHandler {
    void registerEvents(Listener listener);

    void callEvent(Event event);
}
