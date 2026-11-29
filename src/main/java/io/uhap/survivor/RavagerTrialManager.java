package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class RavagerTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int ravagersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        ravagersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The ground trembles..."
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

            var ravager =
                    EntityTypes.RAVAGER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (ravager == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            ravager.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            level.addFreshEntity(
                    ravager
            );

            ravagersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🐂 Survive the Ravager Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + ravagersRemaining
                )
        );
    }

    public static void onRavagerKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (ravagersRemaining > 0) {
            ravagersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && ravagersRemaining <= 0;
    }

    public static int getRavagersRemaining() {
        return ravagersRemaining;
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

    private RavagerTrialManager() {
    }
}