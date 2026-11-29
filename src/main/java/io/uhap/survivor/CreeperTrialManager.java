package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class CreeperTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int creepersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        creepersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "A faint hissing echoes nearby..."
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

            var creeper =
                    EntityTypes.CREEPER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (creeper == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            creeper.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    creeper
            );

            creepersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "💥 Survive the Creeper Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + creepersRemaining
                )
        );
    }

    public static void onCreeperKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (creepersRemaining > 0) {
            creepersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && creepersRemaining <= 0;
    }

    public static int getCreepersRemaining() {
        return creepersRemaining;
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

    private CreeperTrialManager() {
    }
}