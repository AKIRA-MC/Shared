package fr.akiramc.shared.event;

public abstract class Event {
    private String name;

    public final String getName() {
        if (this.name == null) {
            this.name = this.getClass().getSimpleName();
        }

        return this.name;
    }
}
