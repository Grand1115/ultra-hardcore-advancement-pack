package io.uhap.client;

public final class HUDManager {

    private static boolean enabled = true;

    public static boolean isEnabled() {
        return enabled;
    }

    public static void toggle() {
        enabled = !enabled;

        System.out.println(
                "HUD -> "
                        + (enabled ? "ENABLED" : "DISABLED")
        );
    }

    public static void enable() {
        enabled = true;
    }

    public static void disable() {
        enabled = false;
    }

    private HUDManager() {
    }
}