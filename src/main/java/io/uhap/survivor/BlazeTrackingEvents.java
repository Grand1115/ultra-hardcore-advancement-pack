package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;

public final class BlazeTrackingEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    for (ServerPlayer player :
                            server.getPlayerList().getPlayers()) {

                        if (!player.getInventory()
                                .contains(Items.BLAZE_ROD.getDefaultInstance())) {
                            continue;
                        }

                        ContractProgressData data =
                                ContractProgressManager.getData(
                                        player.getUUID()
                                );

                        data.setBlazeRodObtained();
                    }
                }
        );
    }

    private BlazeTrackingEvents() {
    }
}