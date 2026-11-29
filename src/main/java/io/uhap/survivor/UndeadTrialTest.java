package io.uhap.survivor;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class UndeadTrialTest {

    public static void initialize() {

        ServerPlayConnectionEvents.JOIN.register(
                (handler, sender, server) -> {

                    server.execute(
                            () -> UndeadTrialManager.startTrial(
                                    handler.player
                            )
                    );
                }
        );
    }

    private UndeadTrialTest() {
    }
}