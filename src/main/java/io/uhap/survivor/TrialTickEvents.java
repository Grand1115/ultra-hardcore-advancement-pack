package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public final class TrialTickEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    SurvivorTrialManager.updateBossBar();

                    TrialGiantAIManager.tick();
                }
        );
    }

    private TrialTickEvents() {
    }
}