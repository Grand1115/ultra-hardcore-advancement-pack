package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class SilverfishTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int silverfishRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        silverfishRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The walls begin to move..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(60);
             i++) {

            var silverfish =
                    EntityTypes.SILVERFISH.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (silverfish == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            silverfish.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    silverfish
            );

            silverfishRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🐜 Survive the Silverfish Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + silverfishRemaining
                )
        );
    }

    public static void onSilverfishKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (silverfishRemaining > 0) {
            silverfishRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && silverfishRemaining <= 0;
    }

    public static int getSilverfishRemaining() {
        return silverfishRemaining;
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

    private SilverfishTrialManager() {
    }
}