package io.uhap.survivor;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;

public final class GuardianTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int guardiansRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        guardiansRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "Something watches beneath the surface..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(5);
             i++) {

            var guardian =
                    EntityTypes.GUARDIAN.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (guardian == null) {
                continue;
            }

            boolean spawned = false;

            for (int attempt = 0; attempt < 50; attempt++) {

                int xOffset =
                        level.getRandom().nextInt(60) - 30;

                int zOffset =
                        level.getRandom().nextInt(60) - 30;

                double spawnX =
                        serverPlayer.getX() + xOffset;

                double spawnZ =
                        serverPlayer.getZ() + zOffset;

                int spawnY =
                        level.getHeight(
                                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                                (int) spawnX,
                                (int) spawnZ
                        );

                BlockPos waterPos =
                        new BlockPos(
                                (int) spawnX,
                                spawnY - 1,
                                (int) spawnZ
                        );

                if (!level.getBlockState(waterPos)
                        .is(Blocks.WATER)) {
                    continue;
                }

                guardian.setPos(
                        spawnX,
                        spawnY,
                        spawnZ
                );

                level.addFreshEntity(
                        guardian
                );

                guardiansRemaining++;

                spawned = true;

                break;
            }

            if (!spawned) {
                guardian.discard();
            }
        }

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(25);
             i++) {

            var elderGuardian =
                    EntityTypes.ELDER_GUARDIAN.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (elderGuardian == null) {
                continue;
            }

            boolean spawned = false;

            for (int attempt = 0; attempt < 50; attempt++) {

                int xOffset =
                        level.getRandom().nextInt(60) - 30;

                int zOffset =
                        level.getRandom().nextInt(60) - 30;

                double spawnX =
                        serverPlayer.getX() + xOffset;

                double spawnZ =
                        serverPlayer.getZ() + zOffset;

                int spawnY =
                        level.getHeight(
                                net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                                (int) spawnX,
                                (int) spawnZ
                        );

                BlockPos waterPos =
                        new BlockPos(
                                (int) spawnX,
                                spawnY - 1,
                                (int) spawnZ
                        );

                if (!level.getBlockState(waterPos)
                        .is(Blocks.WATER)) {
                    continue;
                }

                elderGuardian.setPos(
                        spawnX,
                        spawnY,
                        spawnZ
                );

                level.addFreshEntity(
                        elderGuardian
                );

                guardiansRemaining++;

                spawned = true;

                break;
            }

            if (!spawned) {
                elderGuardian.discard();
            }
        }

        player.sendSystemMessage(
                Component.literal(
                        "🌊 Survive the Guardian Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + guardiansRemaining
                )
        );
    }

    public static void onGuardianKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (guardiansRemaining > 0) {
            guardiansRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && guardiansRemaining <= 0;
    }

    public static int getGuardiansRemaining() {
        return guardiansRemaining;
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

    private GuardianTrialManager() {
    }
}