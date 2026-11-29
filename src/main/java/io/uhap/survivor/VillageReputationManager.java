package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class VillageReputationManager {

    private static final Map<UUID, Integer> REPUTATION =
            new HashMap<>();

    public static int getReputation(
            UUID playerId
    ) {

        return REPUTATION.getOrDefault(
                playerId,
                0
        );
    }

    public static VillageReputationResult addReputation(
            UUID playerId,
            int amount
    ) {

        int oldReputation =
                getReputation(playerId);

        int newReputation =
                oldReputation + amount;

        REPUTATION.put(
                playerId,
                newReputation
        );

        return new VillageReputationResult(
                oldReputation,
                newReputation
        );
    }

    private VillageReputationManager() {
    }
}