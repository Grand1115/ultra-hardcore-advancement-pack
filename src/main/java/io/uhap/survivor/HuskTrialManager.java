package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class HuskTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int husksRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        husksRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The desert whispers with restless souls..."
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

            var husk =
                    EntityTypes.HUSK.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (husk == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            husk.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    husk
            );

            husksRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🏜 Survive the Husk Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + husksRemaining
                )
        );
    }

    public static void onHuskKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (husksRemaining > 0) {
            husksRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && husksRemaining <= 0;
    }

    public static int getHusksRemaining() {
        return husksRemaining;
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

    private HuskTrialManager() {
    }
}