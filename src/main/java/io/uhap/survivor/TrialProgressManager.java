package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class TrialProgressManager {

    private static final Map<UUID, Integer> COMPLETED_TRIALS =
            new HashMap<>();

    public static void onTrialCompleted(
            ServerPlayer player
    ) {

        int completed =
                COMPLETED_TRIALS.getOrDefault(
                        player.getUUID(),
                        0
                );

        completed++;

        COMPLETED_TRIALS.put(
                player.getUUID(),
                completed
        );

        player.sendSystemMessage(
                Component.literal(
                        "🏆 Trials Completed: "
                                + completed
                )
        );
    }

    public static int getCompletedTrials(
            UUID playerId
    ) {

        return COMPLETED_TRIALS.getOrDefault(
                playerId,
                0
        );
    }

    private TrialProgressManager() {
    }
}