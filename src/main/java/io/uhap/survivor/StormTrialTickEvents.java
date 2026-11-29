package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;

public final class StormTrialTickEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    if (!StormTrialManager.isActive()) {
                        return;
                    }

                    StormTrialManager.tick();

                    if (StormTrialManager.getRemainingTicks() % 200 != 0) {
                        return;
                    }

                    for (ServerPlayer player
                            : server.getPlayerList().getPlayers()) {

                        ServerLevel level =
                                player.level();

                        double strikeX =
                                player.getX()
                                        + level.getRandom().nextInt(30)
                                        - 15;

                        double strikeZ =
                                player.getZ()
                                        + level.getRandom().nextInt(30)
                                        - 15;

                        int strikeY =
                                level.getHeight(
                                        net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING,
                                        (int) strikeX,
                                        (int) strikeZ
                                );

                        var lightning =
                                EntityTypes.LIGHTNING_BOLT.create(
                                        level,
                                        EntitySpawnReason.EVENT
                                );

                        if (lightning == null) {
                            continue;
                        }

                        lightning.setPos(
                                strikeX,
                                strikeY,
                                strikeZ
                        );

                        level.addFreshEntity(
                                lightning
                        );
                    }
                }
        );
    }

    private StormTrialTickEvents() {
    }
}