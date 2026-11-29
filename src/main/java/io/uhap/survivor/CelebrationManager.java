package io.uhap.survivor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class CelebrationManager {

    private static final Set<UUID> CLAIMED =
            new HashSet<>();

    public static boolean hasClaimed(
            UUID playerId
    ) {
        boolean claimed =
                CLAIMED.contains(playerId);

        System.out.println(
                "CELEBRATION CHECK -> "
                        + playerId
                        + " | "
                        + claimed
        );

        return claimed;
    }

    public static void markClaimed(
            UUID playerId
    ) {
        CLAIMED.add(playerId);

        System.out.println(
                "CELEBRATION CLAIMED -> "
                        + playerId
        );
    }

    private CelebrationManager() {
    }
}