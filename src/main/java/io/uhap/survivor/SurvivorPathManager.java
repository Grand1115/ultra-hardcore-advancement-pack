package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SurvivorPathManager {

    private static final Map<UUID, SurvivorPath> PATHS =
            new HashMap<>();

    public static SurvivorPath getPath(
            UUID playerId
    ) {
        return PATHS.get(playerId);
    }

    public static void setPath(
            UUID playerId,
            SurvivorPath path
    ) {
        PATHS.put(
                playerId,
                path
        );
    }

    public static boolean hasPath(
            UUID playerId
    ) {
        return PATHS.containsKey(
                playerId
        );
    }

    private SurvivorPathManager() {
    }
}