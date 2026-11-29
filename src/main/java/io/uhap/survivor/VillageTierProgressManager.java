package io.uhap.survivor;

public final class VillageTierProgressManager {

    public static VillageTier getNextTier(
            int points
    ) {

        for (VillageTier tier
                : VillageTier.values()) {

            if (points < tier.getRequiredPoints()) {
                return tier;
            }
        }

        return null;
    }

    private VillageTierProgressManager() {
    }
}