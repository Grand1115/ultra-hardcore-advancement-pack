package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class StormTrialCompletionEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    if (!StormTrialManager.isActive()) {
                        return;
                    }

                    if (!StormTrialManager.isTrialComplete()) {
                        return;
                    }

                    StormTrialManager.completeTrial();

                    for (ServerPlayer player
                            : server.getPlayerList().getPlayers()) {

                        player.sendSystemMessage(
                                Component.literal(
                                        "================================"
                                )
                        );

                        player.sendSystemMessage(
                                Component.literal(
                                        "🏆 STORM TRIAL COMPLETE!"
                                )
                        );

                        player.sendSystemMessage(
                                Component.literal(
                                        "You survived the storm."
                                )
                        );

                        player.sendSystemMessage(
                                Component.literal(
                                        "================================"
                                )
                        );
                    }
                }
        );
    }

    private StormTrialCompletionEvents() {
    }
}