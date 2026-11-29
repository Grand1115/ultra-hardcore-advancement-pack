package io.uhap.survivor;
import net.minecraft.server.level.ServerLevel;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class UndeadTrialTickEvents {

    private static boolean completed;

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    if (completed) {
                        return;
                    }

                    for (ServerPlayer player
                            : server.getPlayerList().getPlayers()) {

                        if (!UndeadTrialManager.isTrialComplete()) {
                            return;
                        }


                        completed = true;

                        player.sendSystemMessage(
                                Component.literal(
                                        "🏆 UNDEAD TRIAL COMPLETE!"
                                )
                        );
                    }
                }
        );
    }

    public static void reset() {
        completed = false;
    }

    private UndeadTrialTickEvents() {
    }
}