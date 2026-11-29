package io.uhap.survivor;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class SpiderTrialTest {

    public static void initialize() {

        ServerPlayConnectionEvents.JOIN.register(
                (handler, sender, server) -> {

                    server.execute(
                            () -> SpiderTrialManager.startTrial(
                                    handler.player
                            )
                    );
                }
        );
    }

    private SpiderTrialTest() {
    }
}