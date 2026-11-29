package io.uhap.survivor;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class StormTrialTest {

    public static void initialize() {

        ServerPlayConnectionEvents.JOIN.register(
                (handler, sender, server) -> {

                    server.execute(
                            () -> StormTrialManager.startTrial(
                                    handler.player
                            )
                    );
                }
        );
    }

    private StormTrialTest() {
    }
}