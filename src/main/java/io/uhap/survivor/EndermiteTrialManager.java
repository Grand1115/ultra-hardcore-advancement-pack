package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class EndermiteTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int endermitesRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        endermitesRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The fabric of reality begins to tear..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(50);
             i++) {

            var endermite =
                    EntityTypes.ENDERMITE.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (endermite == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            endermite.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    endermite
            );

            endermitesRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🟣 Survive the Endermite Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + endermitesRemaining
                )
        );
    }

    public static void onEndermiteKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (endermitesRemaining > 0) {
            endermitesRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && endermitesRemaining <= 0;
    }

    public static int getEndermitesRemaining() {
        return endermitesRemaining;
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

    private EndermiteTrialManager() {
    }
}