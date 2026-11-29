package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class BlazeTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int blazesRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        blazesRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The heat becomes unbearable..."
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

            var blaze =
                    EntityTypes.BLAZE.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (blaze == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            blaze.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    blaze
            );

            blazesRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🔥 Survive the Blaze Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + blazesRemaining
                )
        );
    }

    public static void onBlazeKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (blazesRemaining > 0) {
            blazesRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && blazesRemaining <= 0;
    }

    public static int getBlazesRemaining() {
        return blazesRemaining;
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

    private BlazeTrialManager() {
    }
}