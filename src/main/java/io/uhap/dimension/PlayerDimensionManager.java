package io.uhap.dimension;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerDimensionManager {

    private static final Map<UUID, io.uhap.dimension.PlayerDimensionData> PLAYERS =
            new HashMap<>();

    public static io.uhap.dimension.PlayerDimensionData getPlayerData(
            UUID playerId
    ) {

        if (!PLAYERS.containsKey(playerId)) {

            PLAYERS.put(
                    playerId,
                    new io.uhap.dimension.PlayerDimensionData()
            );
        }

        return PLAYERS.get(playerId);
    }
}