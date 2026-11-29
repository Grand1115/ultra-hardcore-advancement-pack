package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class VexTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int vexRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        vexRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The air hums with malicious energy..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0; i < 50; i++) {

            var vex =
                    EntityTypes.VEX.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (vex == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            vex.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 10,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    vex
            );

            vexRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "💀 Survive the Vex Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + vexRemaining
                )
        );
    }

    public static void onVexKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (vexRemaining > 0) {
            vexRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && vexRemaining <= 0;
    }

    public static int getVexRemaining() {
        return vexRemaining;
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

    private VexTrialManager() {
    }
}