package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class SpiderTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int spidersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        spidersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "You feel countless eyes watching..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(15);
             i++) {


            var spider =
                    EntityTypes.SPIDER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (spider == null) {
                continue;
            }

            int xOffset;
            int zOffset;

            do {

                xOffset =
                        level.getRandom().nextInt(40) - 20;

                zOffset =
                        level.getRandom().nextInt(40) - 20;

            } while (
                    Math.abs(xOffset) < 20
                            && Math.abs(zOffset) < 20
            );

            spider.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    spider
            );

            spidersRemaining++;
        }

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(15);
             i++) {

            var caveSpider =
                    EntityTypes.CAVE_SPIDER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (caveSpider == null) {
                continue;
            }

            int xOffset;
            int zOffset;

            do {

                xOffset =
                        level.getRandom().nextInt(40) - 20;

                zOffset =
                        level.getRandom().nextInt(40) - 20;

            } while (
                    Math.abs(xOffset) < 20
                            && Math.abs(zOffset) < 20
            );

            caveSpider.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    caveSpider
            );

            spidersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🕷 Survive the Spider Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + spidersRemaining
                )
        );
    }

    public static void onSpiderKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (spidersRemaining > 0) {
            spidersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && spidersRemaining <= 0;
    }

    public static int getSpidersRemaining() {
        return spidersRemaining;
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

    private SpiderTrialManager() {
    }
}