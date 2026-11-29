package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class EndermanTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int endermenRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        endermenRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "You feel watched..."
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


            var enderman =
                    EntityTypes.ENDERMAN.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (enderman == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            enderman.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    enderman
            );

            endermenRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "👁 Survive the Enderman Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + endermenRemaining
                )
        );
    }

    public static void onEndermanKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (endermenRemaining > 0) {
            endermenRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && endermenRemaining <= 0;
    }

    public static int getEndermenRemaining() {
        return endermenRemaining;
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

    private EndermanTrialManager() {
    }
}