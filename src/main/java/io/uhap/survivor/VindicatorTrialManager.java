package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class VindicatorTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int vindicatorsRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        vindicatorsRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "An execution squad approaches..."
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

            var vindicator =
                    EntityTypes.VINDICATOR.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (vindicator == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            vindicator.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    vindicator
            );

            vindicatorsRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🪓 Survive the Vindicator Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + vindicatorsRemaining
                )
        );
    }

    public static void onVindicatorKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (vindicatorsRemaining > 0) {
            vindicatorsRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && vindicatorsRemaining <= 0;
    }

    public static int getVindicatorsRemaining() {
        return vindicatorsRemaining;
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

    private VindicatorTrialManager() {
    }
}