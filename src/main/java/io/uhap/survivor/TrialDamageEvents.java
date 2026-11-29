package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.server.level.ServerPlayer;

public final class TrialDamageEvents {

    public static void initialize() {

        ServerEntityEvents.ENTITY_LOAD.register(
                (entity, level) -> {

                    // Placeholder for future trial protection system
                }
        );
    }

    private TrialDamageEvents() {
    }
}