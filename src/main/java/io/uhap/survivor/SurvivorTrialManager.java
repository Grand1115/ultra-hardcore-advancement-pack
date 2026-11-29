package io.uhap.survivor;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.UUID;

public final class SurvivorTrialManager {

    private static ServerBossEvent TRIAL_BOSS_BAR;

    private static Giant TRIAL_GIANT;

    public static void startTrial(Player player) {

        player.sendSystemMessage(
                Component.literal(
                        "The world is watching."
                )
        );

        player.addEffect(
                new MobEffectInstance(
                        MobEffects.DARKNESS,
                        20 * 60 * 5,
                        0,
                        false,
                        false
                )
        );


        if (player instanceof ServerPlayer serverPlayer) {

            TRIAL_BOSS_BAR = new ServerBossEvent(
                    UUID.randomUUID(),
                    Component.literal(
                            "THE SURVIVOR'S TRIAL"
                    ),
                    BossEvent.BossBarColor.RED,
                    BossEvent.BossBarOverlay.PROGRESS
            );

            TRIAL_BOSS_BAR.setProgress(1.0F);
            TRIAL_BOSS_BAR.addPlayer(serverPlayer);

            ServerLevel level = serverPlayer.level();

            int[] spawnLocation = findSpawnLocation(
                    level,
                    serverPlayer
            );

            double spawnX = spawnLocation[0];
            double spawnY = spawnLocation[1];
            double spawnZ = spawnLocation[2];

            Giant giant = EntityTypes.GIANT.create(
                    level,
                    EntitySpawnReason.EVENT
            );

            if (giant != null) {

                TRIAL_GIANT = giant;

                giant.setPos(
                        spawnX,
                        spawnY,
                        spawnZ
                );

                giant.setHealth(
                        giant.getMaxHealth()
                );

                level.addFreshEntity(
                        giant
                );

                player.sendSystemMessage(
                        Component.literal(
                                "⚔ Defeat the Giant to complete the trial!"
                        )
                );
            }
        }
    }

    public static void completeTrial(
            ServerPlayer player
    ) {

        if (TRIAL_BOSS_BAR != null) {
            TRIAL_BOSS_BAR.removeAllPlayers();
        }

        player.sendSystemMessage(
                Component.literal(
                        "================================"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "🏆 TRIAL COMPLETE!"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "You have overcome the Survivor's Trial."
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "The world acknowledges your achievement."
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "================================"
                )
        );

        player.addItem(
                new ItemStack(
                        Items.NETHER_STAR,
                        1
                )
        );

        player.addItem(
                new ItemStack(
                        Items.ENCHANTED_GOLDEN_APPLE,
                        2
                )
        );

        player.addItem(
                new ItemStack(
                        Items.TOTEM_OF_UNDYING,
                        1
                )
        );

        TRIAL_GIANT = null;
    }

    public static Giant getTrialGiant() {
        return TRIAL_GIANT;
    }

    private static boolean isClearArea(
            ServerLevel level,
            int x,
            int z
    ) {

        int centerY = level.getHeight(
                Heightmap.Types.MOTION_BLOCKING,
                x,
                z
        );

        for (int offsetX = -8; offsetX <= 8; offsetX++) {
            for (int offsetZ = -8; offsetZ <= 8; offsetZ++) {

                int checkY = level.getHeight(
                        Heightmap.Types.MOTION_BLOCKING,
                        x + offsetX,
                        z + offsetZ
                );

                if (Math.abs(checkY - centerY) > 2) {
                    return false;
                }

                BlockPos airCheck = new BlockPos(
                        x + offsetX,
                        checkY + 1,
                        z + offsetZ
                );

                if (!level.getBlockState(
                        airCheck
                ).isAir()) {
                    return false;
                }
            }
        }

        return true;
    }

    private static int[] findSpawnLocation(
            ServerLevel level,
            ServerPlayer player
    ) {

        for (int attempt = 0; attempt < 100; attempt++) {

            int x =
                    (int) player.getX()
                            + level.getRandom().nextInt(80)
                            - 40;

            int z =
                    (int) player.getZ()
                            + level.getRandom().nextInt(80)
                            - 40;

            if (isClearArea(
                    level,
                    x,
                    z
            )) {

                int y = level.getHeight(
                        Heightmap.Types.MOTION_BLOCKING,
                        x,
                        z
                );

                return new int[]{
                        x,
                        y,
                        z
                };
            }
        }

        int fallbackX = (int) player.getX() + 20;
        int fallbackZ = (int) player.getZ();

        int fallbackY = level.getHeight(
                Heightmap.Types.MOTION_BLOCKING,
                fallbackX,
                fallbackZ
        );

        return new int[]{
                fallbackX,
                fallbackY,
                fallbackZ
        };
    }

    public static void updateBossBar() {

        if (TRIAL_BOSS_BAR == null) {
            return;
        }

        if (TRIAL_GIANT == null) {
            return;
        }

        if (!TRIAL_GIANT.isAlive()) {
            return;
        }

        float progress =
                TRIAL_GIANT.getHealth()
                        / TRIAL_GIANT.getMaxHealth();

        TRIAL_BOSS_BAR.setProgress(
                progress
        );
    }

    private SurvivorTrialManager() {
    }
}