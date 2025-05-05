package fr.akiramc.shared.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RegisteredListener {
    private final Listener listener;
    private final EventPriority priority;
}
