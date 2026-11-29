package io.uhap.survivor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ContractProgressManager {

    private static final Map<UUID, ContractProgressData> DATA =
            new HashMap<>();

    public static ContractProgressData getData(
            UUID playerId
    ) {
        return DATA.computeIfAbsent(
                playerId,
                id -> new ContractProgressData()
        );
    }

    private ContractProgressManager() {
    }
}