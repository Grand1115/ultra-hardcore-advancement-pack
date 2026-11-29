package io.uhap.survivor;

public final class TrialAccessibilitySettings {

    private static boolean trialsEnabled = true;

    private static boolean trialAnnouncementsEnabled = true;

    private static boolean bossBarsEnabled = true;

    private static boolean darknessEffectsEnabled = true;

    private static boolean ultimateTrialEnabled = true;

    private static boolean soundsEnabled = true;

    private static boolean autoTotemEnabled = true;

    private static long autoTotemCooldownMillis =
            300000L;

    private static double mobCountMultiplier = 0.5D;

    public static boolean areTrialsEnabled() {
        return trialsEnabled;
    }

    public static void setTrialsEnabled(
            boolean enabled
    ) {
        trialsEnabled = enabled;
    }

    public static boolean areTrialAnnouncementsEnabled() {
        return trialAnnouncementsEnabled;
    }

    public static void setTrialAnnouncementsEnabled(
            boolean enabled
    ) {
        trialAnnouncementsEnabled = enabled;
    }

    public static boolean areBossBarsEnabled() {
        return bossBarsEnabled;
    }

    public static void setBossBarsEnabled(
            boolean enabled
    ) {
        bossBarsEnabled = enabled;
    }

    public static boolean areDarknessEffectsEnabled() {
        return darknessEffectsEnabled;
    }

    public static void setDarknessEffectsEnabled(
            boolean enabled
    ) {
        darknessEffectsEnabled = enabled;
    }

    public static boolean isUltimateTrialEnabled() {
        return ultimateTrialEnabled;
    }

    public static void setUltimateTrialEnabled(
            boolean enabled
    ) {
        ultimateTrialEnabled = enabled;
    }

    public static boolean areSoundsEnabled() {
        return soundsEnabled;
    }

    public static void setSoundsEnabled(
            boolean enabled
    ) {
        soundsEnabled = enabled;
    }

    public static boolean isAutoTotemEnabled() {
        return autoTotemEnabled;
    }

    public static void setAutoTotemEnabled(
            boolean enabled
    ) {
        autoTotemEnabled = enabled;
    }

    public static long getAutoTotemCooldownMillis() {
        return autoTotemCooldownMillis;
    }

    public static double getMobCountMultiplier() {
        return mobCountMultiplier;
    }

    public static void setMobCountMultiplier(
            double multiplier
    ) {
        mobCountMultiplier = multiplier;
    }

    public static int applyMobScaling(
            int amount
    ) {
        return Math.max(
                1,
                (int) Math.round(
                        amount * mobCountMultiplier
                )
        );
    }

    private TrialAccessibilitySettings() {
    }
}