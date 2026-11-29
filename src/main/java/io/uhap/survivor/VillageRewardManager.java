package io.uhap.survivor;

public final class VillageRewardManager {

    public static boolean hasVillageVisitor(
            int points
    ) {
        return points >= 10;
    }

    public static boolean hasVillageScholar(
            int points
    ) {
        return points >= 25;
    }

    public static boolean hasLocalSupplier(
            int points
    ) {
        return points >= 50;
    }

    public static boolean hasVillageTycoon(
            int points
    ) {
        return points >= 100;
    }

    public static boolean hasVillageSupplier(
            int points
    ) {
        return points >= 250;
    }

    private VillageRewardManager() {
    }
}