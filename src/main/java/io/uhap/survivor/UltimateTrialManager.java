package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class UltimateTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int enemiesRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        enemiesRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "Something is very wrong..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        spawn(level, serverPlayer, EntityTypes.ZOMBIE,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.SKELETON,
                TrialAccessibilitySettings.applyMobScaling(10));

        spawn(level, serverPlayer, EntityTypes.SPIDER,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.CAVE_SPIDER,
                TrialAccessibilitySettings.applyMobScaling(10));

        spawn(level, serverPlayer, EntityTypes.PILLAGER,
                TrialAccessibilitySettings.applyMobScaling(10));

        spawn(level, serverPlayer, EntityTypes.VINDICATOR,
                TrialAccessibilitySettings.applyMobScaling(5));

        spawn(level, serverPlayer, EntityTypes.PHANTOM,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.BLAZE,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.PIGLIN,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.PIGLIN_BRUTE,
                TrialAccessibilitySettings.applyMobScaling(5));

        spawn(level, serverPlayer, EntityTypes.WITCH,
                TrialAccessibilitySettings.applyMobScaling(10));

        spawn(level, serverPlayer, EntityTypes.CREEPER,
                TrialAccessibilitySettings.applyMobScaling(20));

        spawn(level, serverPlayer, EntityTypes.ENDERMAN,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.RAVAGER,
                TrialAccessibilitySettings.applyMobScaling(5));

        spawn(level, serverPlayer, EntityTypes.EVOKER,
                TrialAccessibilitySettings.applyMobScaling(15));

        spawn(level, serverPlayer, EntityTypes.VEX,
                TrialAccessibilitySettings.applyMobScaling(30));

        spawn(level, serverPlayer, EntityTypes.DROWNED,
                TrialAccessibilitySettings.applyMobScaling(35));

        spawn(level, serverPlayer, EntityTypes.HUSK,
                TrialAccessibilitySettings.applyMobScaling(40));

        spawn(level, serverPlayer, EntityTypes.STRAY,
                TrialAccessibilitySettings.applyMobScaling(40));

        spawn(level, serverPlayer, EntityTypes.SILVERFISH,
                TrialAccessibilitySettings.applyMobScaling(60));

        spawn(level, serverPlayer, EntityTypes.ENDERMITE,
                TrialAccessibilitySettings.applyMobScaling(50));

        spawn(level, serverPlayer, EntityTypes.VINDICATOR,
                TrialAccessibilitySettings.applyMobScaling(40));

        spawn(level, serverPlayer, EntityTypes.BOGGED,
                TrialAccessibilitySettings.applyMobScaling(50));

        player.sendSystemMessage(
                Component.literal(
                        "☠ ULTIMATE TRIAL!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + enemiesRemaining
                )
        );
    }

    private static void spawn(
            ServerLevel level,
            ServerPlayer player,
            net.minecraft.world.entity.EntityType<?> type,
            int amount
    ) {

        for (int i = 0; i < amount; i++) {

            var mob =
                    type.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (mob == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            mob.setPos(
                    player.getX() + xOffset,
                    player.getY() + 1,
                    player.getZ() + zOffset
            );

            level.addFreshEntity(
                    mob
            );

            enemiesRemaining++;
        }
    }

    public static void onEnemyKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (enemiesRemaining > 0) {
            enemiesRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && enemiesRemaining <= 0;
    }

    public static int getEnemiesRemaining() {
        return enemiesRemaining;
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

    private UltimateTrialManager() {
    }
}