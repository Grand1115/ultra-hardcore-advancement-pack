package io.uhap.survivor;

public final class VillageTierManager {

    public static VillageTier getTier(
            int points
    ) {

        VillageTier result =
                null;

        for (VillageTier tier
                : VillageTier.values()) {

            if (points >= tier.getRequiredPoints()) {
                result = tier;
            }
        }

        return result;
    }

    private VillageTierManager() {
    }
}