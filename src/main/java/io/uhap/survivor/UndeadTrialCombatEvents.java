package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;

public final class UndeadTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Zombie)
                            && !(entity instanceof Skeleton)) {
                        return;
                    }

                    UndeadTrialManager.onUndeadKilled();

                    if (!UndeadTrialManager.isTrialComplete()) {
                        return;
                    }

                    if (!(damageSource.getEntity()
                            instanceof ServerPlayer player)) {
                        return;
                    }

                    UndeadTrialManager.completeTrial();

                    player.sendSystemMessage(
                            Component.literal(
                                    "================================"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "🏆 UNDEAD TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The dead have been defeated."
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

    private UndeadTrialCombatEvents() {
    }
}