package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class WitchTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int witchesRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        witchesRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The smell of strange potions fills the air..."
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

            var witch =
                    EntityTypes.WITCH.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (witch == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            witch.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    witch
            );

            witchesRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🧪 Survive the Witch Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + witchesRemaining
                )
        );
    }

    public static void onWitchKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (witchesRemaining > 0) {
            witchesRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && witchesRemaining <= 0;
    }

    public static int getWitchesRemaining() {
        return witchesRemaining;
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

    private WitchTrialManager() {
    }
}