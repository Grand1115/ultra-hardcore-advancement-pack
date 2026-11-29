package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ContractSealDataManager {

    private static final Map<UUID, Integer> CHARGES =
            new HashMap<>();

    public static int getCharges(
            UUID playerId
    ) {
        return CHARGES.getOrDefault(
                playerId,
                0
        );
    }

    public static void setCharges(
            UUID playerId,
            int charges
    ) {
        CHARGES.put(
                playerId,
                charges
        );
    }

    public static void removeCharge(
            UUID playerId
    ) {
        setCharges(
                playerId,
                Math.max(
                        0,
                        getCharges(playerId) - 1
                )
        );
    }

    private ContractSealDataManager() {
    }
}