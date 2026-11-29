package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class EvokerTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int evokersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        evokersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The air crackles with dark magic..."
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

            var evoker =
                    EntityTypes.EVOKER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (evoker == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            evoker.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    evoker
            );

            evokersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "✨ Survive the Evoker Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + evokersRemaining
                )
        );
    }

    public static void onEvokerKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (evokersRemaining > 0) {
            evokersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && evokersRemaining <= 0;
    }

    public static int getEvokersRemaining() {
        return evokersRemaining;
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

    private EvokerTrialManager() {
    }
}