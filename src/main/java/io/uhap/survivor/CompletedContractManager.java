package io.uhap.survivor;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class CompletedContractManager
{
    private static final Map<UUID, Set<String>>
            COMPLETED_CONTRACTS =
            new HashMap<>();

    public static void completeContract(
            UUID playerId,
            Contract contract
    )
    {
        COMPLETED_CONTRACTS
                .computeIfAbsent(
                        playerId,
                        id -> new HashSet<>()
                )
                .add(contract.name());
    }

    public static boolean hasCompleted(
            UUID playerId,
            Contract contract
    )
    {
        return COMPLETED_CONTRACTS
                .getOrDefault(
                        playerId,
                        Set.of()
                )
                .contains(contract.name());
    }

    private CompletedContractManager()
    {
    }
}