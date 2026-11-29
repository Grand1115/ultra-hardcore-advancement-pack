package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class UndeadTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int undeadRemaining;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        undeadRemaining = 0;


        player.sendSystemMessage(
                Component.literal(
                        "The dead begin to rise..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        ServerLevel level = serverPlayer.level();

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(40);
             i++) {


            Zombie zombie =
                    EntityTypes.ZOMBIE.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (zombie == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(60) - 30;

            int zOffset =
                    level.getRandom().nextInt(60) - 30;

            zombie.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            zombie.setItemSlot(
                    EquipmentSlot.HEAD,
                    new ItemStack(
                            Items.IRON_HELMET
                    )
            );

            zombie.setTarget(
                    serverPlayer
            );

            level.addFreshEntity(
                    zombie
            );
            undeadRemaining++;
        }

        for (int i = 0;
             i < TrialAccessibilitySettings.applyMobScaling(20);
             i++) {

            Skeleton skeleton =
                    EntityTypes.SKELETON.create(
                            level,
                            EntitySpawnReason.EVENT
                    );

            if (skeleton == null) {
                continue;
            }

            int xOffset =
                    level.getRandom().nextInt(60) - 30;

            int zOffset =
                    level.getRandom().nextInt(60) - 30;

            skeleton.setPos(
                    serverPlayer.getX() + xOffset,
                    serverPlayer.getY() + 1,
                    serverPlayer.getZ() + zOffset
            );

            skeleton.setItemSlot(
                    EquipmentSlot.HEAD,
                    new ItemStack(
                            Items.IRON_HELMET
                    )
            );

            skeleton.setTarget(
                    serverPlayer
            );

            level.addFreshEntity(
                    skeleton
            );
            undeadRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "☠ Survive the Undead Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + undeadRemaining
                )
        );
    }

    public static void onUndeadKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (undeadRemaining > 0) {
            undeadRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && undeadRemaining <= 0;
    }

    public static int getUndeadRemaining() {
        return undeadRemaining;
    }

    public static void completeTrial() {
        ACTIVE_TRIAL = false;
    }

    public static boolean isActive() {
        return ACTIVE_TRIAL;
    }

    private UndeadTrialManager() {
    }
}