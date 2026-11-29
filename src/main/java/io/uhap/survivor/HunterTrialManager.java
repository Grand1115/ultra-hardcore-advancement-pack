package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class HunterTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int huntersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        huntersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "You feel a presence nearby..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(35);
             i++) {

            var pillager =
                    EntityTypes.PILLAGER.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (pillager == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            pillager.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            pillager.setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(
                            net.minecraft.world.item.Items.CROSSBOW
                    )
            );

            level.addFreshEntity(
                    pillager
            );

            huntersRemaining++;
        }

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(15);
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

            huntersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🏹 Survive the Hunter Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + huntersRemaining
                )
        );
    }

    public static void onHunterKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (huntersRemaining > 0) {
            huntersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && huntersRemaining <= 0;
    }

    public static int getHuntersRemaining() {
        return huntersRemaining;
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

    private HunterTrialManager() {
    }
}