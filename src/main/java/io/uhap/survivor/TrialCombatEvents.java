package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Giant;

public final class TrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Giant)) {
                        return;
                    }

                    if (!(damageSource.getEntity()
                            instanceof ServerPlayer player)) {
                        return;
                    }

                    SurvivorTrialManager.completeTrial(
                            player
                    );
                }
        );
    }

    private TrialCombatEvents() {
    }
}