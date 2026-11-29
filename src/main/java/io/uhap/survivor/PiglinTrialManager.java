package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;

public final class PiglinTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int piglinsRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        piglinsRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The smell of gold fills the air..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(25);
             i++) {

            var piglin =
                    EntityTypes.PIGLIN.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (piglin == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            piglin.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            piglin.setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(
                            net.minecraft.world.item.Items.CROSSBOW
                    )
            );


            level.addFreshEntity(
                    piglin
            );

            piglinsRemaining++;
        }

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(10);
             i++) {


            var brute =
                    EntityTypes.PIGLIN_BRUTE.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (brute == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(40) - 20;

            int zOffset =
                    level.getRandom().nextInt(40) - 20;

            brute.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            brute.setItemSlot(
                    net.minecraft.world.entity.EquipmentSlot.MAINHAND,
                    new net.minecraft.world.item.ItemStack(
                            net.minecraft.world.item.Items.GOLDEN_AXE
                    )
            );

            level.addFreshEntity(
                    brute
            );

            piglinsRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🪙 Survive the Piglin Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + piglinsRemaining
                )
        );
    }

    public static void onPiglinKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (piglinsRemaining > 0) {
            piglinsRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && piglinsRemaining <= 0;
    }

    public static int getPiglinsRemaining() {
        return piglinsRemaining;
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

    private PiglinTrialManager() {
    }
}