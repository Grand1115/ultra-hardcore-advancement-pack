package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SurvivorPointsManager {

    private static final Map<UUID, Integer> PLAYER_POINTS =
            new HashMap<>();

    public static int getPoints(UUID playerId) {
        return PLAYER_POINTS.getOrDefault(playerId, 0);
    }

    public static SurvivorProgressResult addPointsWithResult(
            UUID playerId,
            int amount
    ) {

        int oldPoints =
                getPoints(playerId);

        SurvivorRank oldRank =
                SurvivorRankManager.getRank(
                        oldPoints
                );

        int newPoints =
                oldPoints + amount;

        PLAYER_POINTS.put(
                playerId,
                newPoints
        );

        SurvivorRank newRank =
                SurvivorRankManager.getRank(
                        newPoints
                );

        return new SurvivorProgressResult(
                oldRank,
                newRank
        );
    }

    public static void addPoints(
            UUID playerId,
            int amount
    ) {

        PLAYER_POINTS.put(
                playerId,
                getPoints(playerId) + amount
        );
    }

    public static void setPoints(
            UUID playerId,
            int points
    ) {
        PLAYER_POINTS.put(playerId, points);
    }

    private SurvivorPointsManager() {
    }
}