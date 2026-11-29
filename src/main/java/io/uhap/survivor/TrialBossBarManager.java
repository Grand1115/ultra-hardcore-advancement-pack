package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;

import java.util.UUID;

public final class TrialBossBarManager {

    private static ServerBossEvent BOSS_BAR;

    private static int maxValue;

    public static void start(
            ServerPlayer player,
            String title,
            int total
    ) {

        maxValue = total;

        BOSS_BAR = new ServerBossEvent(
                UUID.randomUUID(),
                Component.literal(
                        title + " - " + total + " Remaining"
                ),
                BossEvent.BossBarColor.RED,
                BossEvent.BossBarOverlay.PROGRESS
        );

        BOSS_BAR.setProgress(
                1.0F
        );

        BOSS_BAR.addPlayer(
                player
        );
    }

    public static void update(
            int remaining
    ) {

        if (BOSS_BAR == null) {
            return;
        }

        float progress =
                Math.max(
                        0F,
                        (float) remaining
                                / (float) maxValue
                );

        BOSS_BAR.setProgress(
                progress
        );

        BOSS_BAR.setName(
                Component.literal(
                        remaining + " Remaining"
                )
        );
    }

    public static void end() {

        if (BOSS_BAR != null) {
            BOSS_BAR.removeAllPlayers();
        }

        BOSS_BAR = null;
    }

    private TrialBossBarManager() {
    }
}