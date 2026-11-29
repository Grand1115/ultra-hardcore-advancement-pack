package io.uhap.survivor;

import io.uhap.journal.PlayerJournalManager;

import java.util.UUID;

public final class AdvancementChecker
{
    public static boolean hasRequirement(
            UUID playerId,
            String requirement
    )
    {
        System.out.println(
                "ADVANCEMENT CHECK -> "
                        + requirement
        );

        System.out.println(
                "CHECKING -> "
                        + requirement
                        + " = "
                        + PlayerJournalManager.hasCompletedAdvancement(
                        playerId,
                        requirement
                )
        );

        return PlayerJournalManager
                .hasCompletedAdvancement(
                        playerId,
                        requirement
                );
    }

    private AdvancementChecker()
    {
    }
}