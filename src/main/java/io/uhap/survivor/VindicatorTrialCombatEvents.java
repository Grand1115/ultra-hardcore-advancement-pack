package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.illager.Vindicator;

public final class VindicatorTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Vindicator)) {
                        return;
                    }

                    VindicatorTrialManager.onVindicatorKilled();

                    if (!VindicatorTrialManager.isTrialComplete()) {
                        return;
                    }

                    VindicatorTrialManager.completeTrial();

                    ServerPlayer player =
                            VindicatorTrialManager.getTrialPlayer();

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
                                    "🏆 VINDICATOR TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The executioners have fallen."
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

    private VindicatorTrialCombatEvents() {
    }
}