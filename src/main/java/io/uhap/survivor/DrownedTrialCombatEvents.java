package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.zombie.Drowned;

public final class DrownedTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Drowned)) {
                        return;
                    }

                    DrownedTrialManager.onDrownedKilled();

                    if (!DrownedTrialManager.isTrialComplete()) {
                        return;
                    }

                    DrownedTrialManager.completeTrial();

                    ServerPlayer player =
                            DrownedTrialManager.getTrialPlayer();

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
                                    "🏆 DROWNED TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The waters grow calm once more."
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

    private DrownedTrialCombatEvents() {
    }
}