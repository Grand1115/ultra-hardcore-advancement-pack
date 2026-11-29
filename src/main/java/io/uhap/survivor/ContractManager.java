package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ContractManager {

    private static final Map<UUID, Integer> ACTIVE_CONTRACTS =
            new HashMap<>();

    public static int getActiveContracts(
            UUID playerId
    ) {
        return ACTIVE_CONTRACTS.getOrDefault(
                playerId,
                0
        );
    }

    public static void setActiveContracts(
            UUID playerId,
            int amount
    ) {
        ACTIVE_CONTRACTS.put(
                playerId,
                Math.max(0, amount)
        );
    }

    public static void addContract(
            UUID playerId
    ) {
        ACTIVE_CONTRACTS.put(
                playerId,
                getActiveContracts(playerId) + 1
        );
    }

    public static void completeContract(
            UUID playerId
    ) {
        ACTIVE_CONTRACTS.put(
                playerId,
                Math.max(
                        0,
                        getActiveContracts(playerId) - 1
                )
        );
    }

    private ContractManager() {
    }
}