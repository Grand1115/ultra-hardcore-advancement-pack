package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

public final class DimensionTrackingEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    for (ServerPlayer player :
                            server.getPlayerList().getPlayers()) {

                        ContractProgressData data =
                                ContractProgressManager.getData(
                                        player.getUUID()
                                );

                        if (player.level().dimension()
                                == Level.NETHER) {

                            data.setNetherVisited();
                        }

                        if (player.level().dimension()
                                == Level.END) {

                            data.setEndVisited();
                        }
                    }
                }
        );
    }

    private DimensionTrackingEvents() {
    }
}