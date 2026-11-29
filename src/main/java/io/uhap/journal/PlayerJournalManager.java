package io.uhap.journal;

import io.uhap.journal.SurvivorPath;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerJournalManager
{
    private static final Map<UUID, PlayerJournalData>
            PLAYERS =
            new HashMap<>();

    public static PlayerJournalData getPlayerData(
            UUID playerId
    )
    {
        if (!PLAYERS.containsKey(playerId))
        {
            PLAYERS.put(
                    playerId,
                    new PlayerJournalData()
            );
        }

        return PLAYERS.get(
                playerId
        );
    }

    public static void choosePath(
            UUID playerId,
            SurvivorPath path
    )
    {
        PlayerJournalData data =
                getPlayerData(
                        playerId
                );

        data.setSelectedPath(
                path
        );
    }

    public static void updateAdvancementCount(
            UUID playerId,
            int advancementCount
    )
    {
        PlayerJournalData data =
                getPlayerData(
                        playerId
                );

        data.getProgress()
                .setAdvancementCount(
                        advancementCount
                );

        data.updateRank();
    }

    public static boolean hasCompletedAdvancement(
            UUID playerId,
            String advancementId
    )
    {
        return getPlayerData(
                playerId
        )
                .getProgress()
                .hasCompletedAdvancement(
                        advancementId
                );
    }
}