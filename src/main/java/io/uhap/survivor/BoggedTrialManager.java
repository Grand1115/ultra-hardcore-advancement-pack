package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class BoggedTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int boggedRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        boggedRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "A toxic mist spreads across the land..."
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

            var bogged =
                    EntityTypes.BOGGED.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (bogged == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            bogged.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    bogged
            );

            boggedRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "☣ Survive the Bogged Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + boggedRemaining
                )
        );
    }

    public static void onBoggedKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (boggedRemaining > 0) {
            boggedRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && boggedRemaining <= 0;
    }

    public static int getBoggedRemaining() {
        return boggedRemaining;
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

    private BoggedTrialManager() {
    }
}