package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Blaze;

public final class BlazeTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Blaze)) {
                        return;
                    }

                    BlazeTrialManager.onBlazeKilled();

                    if (!BlazeTrialManager.isTrialComplete()) {
                        return;
                    }

                    BlazeTrialManager.completeTrial();

                    ServerPlayer player =
                            BlazeTrialManager.getTrialPlayer();

                    if (player == null) {
                        return;
                    }

                    player.sendSystemMessage(
                            Component.literal(
                                    "================================"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "🏆 BLAZE TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The flames have been extinguished."
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "================================"
                            )
                    );
                }
        );
    }

    private BlazeTrialCombatEvents() {
    }
}