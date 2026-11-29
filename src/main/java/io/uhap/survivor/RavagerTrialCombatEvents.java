package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Ravager;

public final class RavagerTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Ravager)) {
                        return;
                    }

                    RavagerTrialManager.onRavagerKilled();

                    if (!RavagerTrialManager.isTrialComplete()) {
                        return;
                    }

                    RavagerTrialManager.completeTrial();

                    ServerPlayer player =
                            RavagerTrialManager.getTrialPlayer();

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
                                    "🏆 RAVAGER TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The beasts have been defeated."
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

    private RavagerTrialCombatEvents() {
    }
}