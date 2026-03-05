package com.vbbank.core;

/**
 * Teammate-friendly intent: set intent right before the action.
 * This is stored per thread (TestNG/Cucumber parallel safe).
 */
public final class IntentContext {

    private static final ThreadLocal<String> TL = new ThreadLocal<>();

    private IntentContext() {}

    public static void set(String intent) {
        TL.set(intent);
    }

    public static String getOrDefault(String def) {
        String v = TL.get();
        return (v == null || v.isBlank()) ? def : v;
    }

    public static void clear() {
        TL.remove();
    }
}
