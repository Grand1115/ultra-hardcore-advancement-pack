package io.uhap.survivor;

public final class SurvivorTitleManager {

    public static String getTitle(int points) {

        if (points >= 1000) {
            return "Legend";
        }

        if (points >= 750) {
            return "Master Survivor";
        }

        if (points >= 500) {
            return "Elite Survivor";
        }

        if (points >= 250) {
            return "Veteran";
        }

        if (points >= 100) {
            return "Survivor";
        }

        return "Novice";
    }

    private SurvivorTitleManager() {
    }
}