package fr.akiramc.shared.util.concurrent;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import fr.akiramc.shared.ClientAPI;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;
import java.util.logging.Level;

public class CombinedExecutor implements ExecutorService, ScheduledExecutorService {
    private final ScheduledExecutorService scheduledExecutorService;
    private final ExecutorService staticExecutorService;

    private final ClientAPI clientAPI;

    public CombinedExecutor(ClientAPI clientAPI, String executorName) {
        this.clientAPI = clientAPI;

        scheduledExecutorService = new ScheduledThreadPoolExecutor(4, new ThreadFactoryBuilder().setNameFormat(executorName + " Scheduled Pool Thread #%1$d").build());
        staticExecutorService = new DynamicResizeThreadPoolExecutor(clientAPI, executorName);
    }

    private Runnable wrapRunnable(Runnable runnable) {
        return () -> {
            try {
                runnable.run();
            } catch (Exception e) {
                clientAPI.getLogger().log(Level.SEVERE, "Uncaught exception in thread", e);
            }
        };
    }

    private <V> Callable<V> wrapCallable(Callable<V> callable) {
        return () -> {
            try {
                return callable.call();
            } catch (Exception e) {
                clientAPI.getLogger().log(Level.SEVERE, "Uncaught exception in callable", e);
                throw e;
            }
        };
    }

    @NotNull
    @Override
    public ScheduledFuture<?> schedule(@NotNull Runnable command, long delay, @NotNull TimeUnit unit) {
        return scheduledExecutorService.schedule(wrapRunnable(command), delay, unit);
    }

    @NotNull
    @Override
    public <V> ScheduledFuture<V> schedule(@NotNull Callable<V> callable, long delay, @NotNull TimeUnit unit) {
        return scheduledExecutorService.schedule(wrapCallable(callable), delay, unit);
    }

    @NotNull
    @Override
    public ScheduledFuture<?> scheduleAtFixedRate(@NotNull Runnable command, long initialDelay, long period, @NotNull TimeUnit unit) {
        return scheduledExecutorService.scheduleAtFixedRate(wrapRunnable(command), initialDelay, period, unit);
    }

    @NotNull
    @Override
    public ScheduledFuture<?> scheduleWithFixedDelay(@NotNull Runnable command, long initialDelay, long delay, @NotNull TimeUnit unit) {
        return scheduledExecutorService.scheduleWithFixedDelay(wrapRunnable(command), initialDelay, delay, unit);
    }

    @NotNull
    @Override
    public <T> Future<T> submit(@NotNull Callable<T> task) {
        return staticExecutorService.submit(wrapCallable(task));
    }

    @NotNull
    @Override
    public <T> Future<T> submit(@NotNull Runnable task, T result) {
        return staticExecutorService.submit(wrapRunnable(task), result);
    }

    @NotNull
    @Override
    public Future<?> submit(@NotNull Runnable task) {
        return staticExecutorService.submit(wrapRunnable(task));
    }

    @NotNull
    @Override
    public <T> List<Future<T>> invokeAll(@NotNull Collection<? extends Callable<T>> tasks) throws InterruptedException {
        List<Callable<T>> wrappedTasks = new ArrayList<>();
        for (Callable<T> task : tasks) {
            wrappedTasks.add(wrapCallable(task));
        }
        return staticExecutorService.invokeAll(wrappedTasks);
    }

    @NotNull
    @Override
    public <T> List<Future<T>> invokeAll(@NotNull Collection<? extends Callable<T>> tasks, long timeout, @NotNull TimeUnit unit)
            throws InterruptedException {
        List<Callable<T>> wrappedTasks = new ArrayList<>();
        for (Callable<T> task : tasks) {
            wrappedTasks.add(wrapCallable(task));
        }
        return staticExecutorService.invokeAll(wrappedTasks, timeout, unit);
    }

    @NotNull
    @Override
    public <T> T invokeAny(@NotNull Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        List<Callable<T>> wrappedTasks = new ArrayList<>();
        for (Callable<T> task : tasks) {
            wrappedTasks.add(wrapCallable(task));
        }
        return staticExecutorService.invokeAny(wrappedTasks);
    }

    @Override
    public <T> T invokeAny(@NotNull Collection<? extends Callable<T>> tasks, long timeout, @NotNull TimeUnit unit)
            throws InterruptedException, ExecutionException, TimeoutException {
        List<Callable<T>> wrappedTasks = new ArrayList<>();
        for (Callable<T> task : tasks) {
            wrappedTasks.add(wrapCallable(task));
        }
        return staticExecutorService.invokeAny(wrappedTasks, timeout, unit);
    }

    @Override
    public void execute(@NotNull Runnable command) {
        staticExecutorService.execute(wrapRunnable(command));
    }

    // The remaining shutdown methods remain the same
    @Override
    public void shutdown() {
        scheduledExecutorService.shutdown();
        staticExecutorService.shutdown();
    }

    @NotNull
    @Override
    public List<Runnable> shutdownNow() {
        List<Runnable> running = new ArrayList<>();
        running.addAll(scheduledExecutorService.shutdownNow());
        running.addAll(staticExecutorService.shutdownNow());
        return running;
    }

    @Override
    public boolean isShutdown() {
        return scheduledExecutorService.isShutdown() && staticExecutorService.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return scheduledExecutorService.isTerminated() && staticExecutorService.isTerminated();
    }

    @Override
    public boolean awaitTermination(long timeout, @NotNull TimeUnit unit) throws InterruptedException {
        if (!scheduledExecutorService.isTerminated()) {
            return scheduledExecutorService.awaitTermination(timeout, unit);
        }
        return staticExecutorService.awaitTermination(timeout, unit);
    }
}