package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Guardian;

public final class GuardianTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Guardian)
                            && !(entity instanceof ElderGuardian)) {
                        return;
                    }

                    GuardianTrialManager.onGuardianKilled();

                    if (!GuardianTrialManager.isTrialComplete()) {
                        return;
                    }

                    GuardianTrialManager.completeTrial();

                    ServerPlayer player =
                            GuardianTrialManager.getTrialPlayer();

                    if (player == null) {
                        return;
                    }

                    TrialProgressManager.onTrialCompleted(
                            player
                    );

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
                                    "🏆 GUARDIAN TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "The depths grow silent."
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

    private GuardianTrialCombatEvents() {
    }
}