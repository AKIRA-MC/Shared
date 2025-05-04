package fr.akiramc.shared.event;

import fr.akiramc.shared.ClientAPI;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@RequiredArgsConstructor
public class ClientEventHandler implements EventHandler {
    private final ClientAPI clientAPI;
    private final Map<Class<? extends Event>, List<RegisteredListener>> listeners = new ConcurrentHashMap<>();
    private final Map<Class<? extends Event>, List<Method>> eventMethodsCache = new ConcurrentHashMap<>();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    @Override
    public void registerEvents(Listener listener) {
        for (var method : listener.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Subscribe.class)) {
                var annotation = method.getAnnotation(Subscribe.class);
                var parameterTypes = method.getParameterTypes();

                if (parameterTypes.length != 1 || !Event.class.isAssignableFrom(parameterTypes[0])) {
                    continue;
                }

                @SuppressWarnings("unchecked")
                Class<? extends Event> eventClass = (Class<? extends Event>) parameterTypes[0];

                var registeredListener = new RegisteredListener(listener, this, annotation.priority());

                lock.writeLock().lock();
                try {
                    listeners.computeIfAbsent(eventClass, _ -> new ArrayList<>()).add(registeredListener);
                    listeners.get(eventClass).sort((a, b) -> b.getPriority().getPriority() - a.getPriority().getPriority());
                } finally {
                    lock.writeLock().unlock();
                }
            }
        }
    }

    @Override
    public void callEvent(Event event) {
        var eventClass = event.getClass();
        List<RegisteredListener> eventListeners;

        lock.readLock().lock();
        try {
            eventListeners = listeners.get(eventClass);
            if (eventListeners == null) return;
            eventListeners = new ArrayList<>(eventListeners);
        } finally {
            lock.readLock().unlock();
        }

        for (var listener : eventListeners) {
            try {
                var methods = getEventMethod(listener.getListener().getClass(), eventClass);
                for (var method : methods) {
                    method.invoke(listener.getListener(), event);
                }
            } catch (Exception e) {
                clientAPI.getLogger().severe("Error while calling event " + eventClass.getName() +
                        " in listener " + listener.getListener().getClass().getName());
                e.printStackTrace();
            }
        }
    }

    private List<Method> getEventMethod(Class<?> listenerClass, Class<? extends Event> eventClass) {
        return eventMethodsCache.computeIfAbsent(eventClass, _ -> {
            List<Method> methods = new ArrayList<>();
            for (var method : listenerClass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(Subscribe.class) && method.getParameterCount() == 1 &&
                        method.getParameterTypes()[0].isAssignableFrom(eventClass)) {
                    methods.add(method);
                }
            }

            return methods;
        });
    }

    public void unregisterEvents(Listener listener) {
        lock.writeLock().lock();
        try {
            listeners.values().forEach(list -> list.removeIf(registered -> registered.getListener() == listener));
            listeners.entrySet().removeIf(entry -> entry.getValue().isEmpty());
        } finally {
            lock.writeLock().unlock();
        }
    }
}
