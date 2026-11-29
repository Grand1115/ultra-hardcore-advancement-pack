package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;

public final class PiglinTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Piglin)
                            && !(entity instanceof PiglinBrute)) {
                        return;
                    }

                    PiglinTrialManager.onPiglinKilled();

                    if (!PiglinTrialManager.isTrialComplete()) {
                        return;
                    }

                    PiglinTrialManager.completeTrial();

                    ServerPlayer player =
                            PiglinTrialManager.getTrialPlayer();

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
                                    "🏆 PIGLIN TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The gold-hungry horde has fallen."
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

    private PiglinTrialCombatEvents() {
    }
}