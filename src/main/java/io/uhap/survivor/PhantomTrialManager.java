package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class PhantomTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int phantomsRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        phantomsRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The sky darkens above you..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(30);
             i++) {

            var phantom =
                    EntityTypes.PHANTOM.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (phantom == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            phantom.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 25,
                    serverPlayer.getZ() + zOffset
            );

            phantom.addEffect(
                    new net.minecraft.world.effect.MobEffectInstance(
                            net.minecraft.world.effect.MobEffects.FIRE_RESISTANCE,
                            Integer.MAX_VALUE,
                            0,
                            false,
                            false
                    )
            );

            level.addFreshEntity(
                    phantom
            );

            phantomsRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🌙 Survive the Phantom Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + phantomsRemaining
                )
        );
    }

    public static void onPhantomKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (phantomsRemaining > 0) {
            phantomsRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && phantomsRemaining <= 0;
    }

    public static int getPhantomsRemaining() {
        return phantomsRemaining;
    }

    public static ServerPlayer getTrialPlayer() {
        return trialPlayer;
    }

    public static void completeTrial() {
        ACTIVE_TRIAL = false;
    }

    public static boolean isActive() {
        return ACTIVE_TRIAL;
    }

    private PhantomTrialManager() {
    }
}