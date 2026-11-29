package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class PillagerTrialManager {

    private static boolean ACTIVE_TRIAL;

    private static int pillagersRemaining;

    private static ServerPlayer trialPlayer;

    public static void startTrial(
            Player player
    ) {

        ACTIVE_TRIAL = true;

        pillagersRemaining = 0;

        player.sendSystemMessage(
                Component.literal(
                        "The sound of crossbows echoes nearby..."
                )
        );

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        trialPlayer = serverPlayer;

        ServerLevel level = serverPlayer.level();

        for (int i = 0; i < 50; i++) {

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
                    EquipmentSlot.MAINHAND,
                    new ItemStack(
                            Items.CROSSBOW
                    )
            );

            level.addFreshEntity(
                    pillager
            );

            pillagersRemaining++;
        }

        player.sendSystemMessage(
                Component.literal(
                        "🏹 Survive the Pillager Trial!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Enemies Remaining: "
                                + pillagersRemaining
                )
        );
    }

    public static void onPillagerKilled() {

        if (!ACTIVE_TRIAL) {
            return;
        }

        if (pillagersRemaining > 0) {
            pillagersRemaining--;
        }
    }

    public static boolean isTrialComplete() {
        return ACTIVE_TRIAL && pillagersRemaining <= 0;
    }

    public static int getPillagersRemaining() {
        return pillagersRemaining;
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

    private PillagerTrialManager() {
    }
}