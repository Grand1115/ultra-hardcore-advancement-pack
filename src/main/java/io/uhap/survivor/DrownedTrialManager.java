package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class DrownedTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int drownedRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        drownedRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The waters stir with restless souls..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(35);
             i++) {

            var drowned =
                    EntityTypes.DROWNED.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (drowned == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            drowned.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    drowned
            );

            drownedRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🌊 Survive the Drowned Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + drownedRemaining
                )
        );
    }

    public static void onDrownedKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (drownedRemaining > 0) {
            drownedRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && drownedRemaining <= 0;
    }

    public static int getDrownedRemaining() {
        return drownedRemaining;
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

    private DrownedTrialManager() {
    }
}