package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.illager.Evoker;

public final class EvokerTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Evoker)) {
                        return;
                    }

                    EvokerTrialManager.onEvokerKilled();

                    if (!EvokerTrialManager.isTrialComplete()) {
                        return;
                    }

                    EvokerTrialManager.completeTrial();

                    ServerPlayer player =
                            EvokerTrialManager.getTrialPlayer();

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
                                    "🏆 EVOKER TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The dark magic fades away."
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

    private EvokerTrialCombatEvents() {
    }
}