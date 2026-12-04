package net.bigchickenlibrary.modules.developer.debug;

import net.bigchickenlibrary.core.logging.BigChickenLogger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Debug tools for runtime inspection and debugging.
 */
public final class DebugTools {

    private final Map<String, Long> timers = new ConcurrentHashMap<>();

    /**
     * Starts a named timer.
     *
     * @param name the timer name
     */
    public void startTimer(String name) {
        timers.put(name, System.nanoTime());
    }

    /**
     * Stops a named timer and returns the elapsed time in milliseconds.
     *
     * @param name the timer name
     * @return elapsed time in ms, or -1 if timer not found
     */
    public long stopTimer(String name) {
        Long start = timers.remove(name);
        if (start == null) return -1;
        return (System.nanoTime() - start) / 1_000_000;
    }

    /**
     * Logs a debug message with the current stack trace.
     *
     * @param message the message to log
     */
    public void logStackTrace(String message) {
        BigChickenLogger.debug("=== DEBUG: {} ===", message);
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        for (int i = 2; i < Math.min(stack.length, 10); i++) {
            BigChickenLogger.debug("  at {}", stack[i]);
        }
    }

    /**
     * Prints all system properties for debugging.
     */
    public void printSystemInfo() {
        BigChickenLogger.debug("=== System Information ===");
        BigChickenLogger.debug("Java: {}", System.getProperty("java.version"));
        BigChickenLogger.debug("OS: {}", System.getProperty("os.name"));
        BigChickenLogger.debug("Arch: {}", System.getProperty("os.arch"));
        BigChickenLogger.debug("Cores: {}", Runtime.getRuntime().availableProcessors());
        BigChickenLogger.debug("Max Memory: {}MB",
                Runtime.getRuntime().maxMemory() / (1024 * 1024));
    }

    /**
     * Logs a heap usage snapshot.
     */
    public void logHeapUsage() {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        long max = runtime.maxMemory();
        BigChickenLogger.debug("Heap: {}MB used / {}MB max",
                used / (1024 * 1024), max / (1024 * 1024));
    }
}
