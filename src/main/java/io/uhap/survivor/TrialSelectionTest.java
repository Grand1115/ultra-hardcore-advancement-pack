package io.uhap.survivor;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public final class TrialSelectionTest {

    public static void initialize() {

        ServerPlayConnectionEvents.JOIN.register(
                (handler, sender, server) -> {

                    server.execute(
                            () -> TrialSelectionManager.startRandomTrial(
                                    handler.player
                            )
                    );
                }
        );
    }

    private TrialSelectionTest() {
    }
}