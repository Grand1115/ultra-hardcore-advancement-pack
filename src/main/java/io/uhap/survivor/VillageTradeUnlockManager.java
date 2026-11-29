package io.uhap.survivor;

import java.util.UUID;

public final class VillageTradeUnlockManager {

    public static boolean isUnlocked(
            UUID playerId,
            String profession
    ) {

        int points =
                SurvivorPointsManager.getPoints(
                        playerId
                );

        return switch (
                profession.toLowerCase()
                ) {

            case "farmer" -> true;

            case "fisherman" ->
                    points >= 25;

            case "shepherd" ->
                    points >= 50;

            case "fletcher" ->
                    points >= 75;

            case "librarian" ->
                    points >= 100;

            case "cartographer" ->
                    points >= 150;

            case "toolsmith" ->
                    points >= 250;

            case "weaponsmith" ->
                    points >= 500;

            case "armorer" ->
                    points >= 750;

            case "cleric" ->
                    points >= 1000;

            default -> true;
        };
    }

    private VillageTradeUnlockManager() {
    }
}