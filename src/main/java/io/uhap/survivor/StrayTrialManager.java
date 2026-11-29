package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class StrayTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int straysRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        straysRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The cold wind cuts through the air..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(40);
             i++) {

            var stray =
                    EntityTypes.STRAY.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (stray == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            stray.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    stray
            );

            straysRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "❄ Survive the Stray Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + straysRemaining
                )
        );
    }

    public static void onStrayKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (straysRemaining > 0) {
            straysRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && straysRemaining <= 0;
    }

    public static int getStraysRemaining() {
        return straysRemaining;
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

    private StrayTrialManager() {
    }
}