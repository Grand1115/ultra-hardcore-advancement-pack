package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.raid.Raid;

import java.util.HashSet;
import java.util.Set;

public final class RaidTrackingEvents {

    private static final Set<Integer> COUNTED_RAIDS =
            new HashSet<>();

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    server.getPlayerList()
                            .getPlayers()
                            .forEach(player -> {

                                Raid raid =
                                        ((ServerLevel) player.level())
                                                .getRaidAt(
                                                        player.blockPosition()
                                                );

                                if (raid == null) {
                                    return;
                                }

                                if (!raid.isVictory()) {
                                    return;
                                }

                                int raidId =
                                        System.identityHashCode(raid);

                                if (COUNTED_RAIDS.contains(raidId)) {
                                    return;
                                }

                                COUNTED_RAIDS.add(raidId);

                                ContractProgressData data =
                                        ContractProgressManager.getData(
                                                player.getUUID()
                                        );

                                data.addRaidWin();
                            });
                }
        );
    }

    private RaidTrackingEvents() {
    }
}