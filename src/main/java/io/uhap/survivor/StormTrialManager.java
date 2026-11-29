package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class StormTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int remainingTicks;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        remainingTicks = 20 * 60 * 3;

        player.sendSystemMessage(
                Component.literal(
                        "The sky grows restless..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        ServerLevel level = serverPlayer.level();

        serverPlayer.addEffect(
                new MobEffectInstance(
                        MobEffects.DARKNESS,
                        remainingTicks,
                        0,
                        false,
                        false
                )
        );

        serverPlayer.addEffect(
                new MobEffectInstance(
                        MobEffects.WEAKNESS,
                        remainingTicks,
                        0,
                        false,
                        false
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "⛈ Survive the Storm Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Survive for 3 minutes."
                )
        );
    }

    public static void tick() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (remainingTicks > 0) {
            remainingTicks--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && remainingTicks <= 0;
    }

    public static int getRemainingTicks() {
        return remainingTicks;
    }

    public static void completeTrial() {
        ACTIVE_TRIAL = false;
    }

    public static boolean isActive() {
        return ACTIVE_TRIAL;
    }

    private StormTrialManager() {
    }
}