package io.uhap.client;

import io.uhap.journal.PlayerJournalData;
import io.uhap.journal.PlayerJournalManager;
import io.uhap.journal.SurvivorObjectiveManager;
import io.uhap.survivor.ContractManager;
import io.uhap.survivor.SurvivorPointsManager;
import io.uhap.survivor.SurvivorRankManager;
import io.uhap.survivor.SurvivorTitleManager;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class SurvivorTrackerHud implements HudElement {

    @Override
    public void extractRenderState(
            GuiGraphicsExtractor graphics,
            DeltaTracker deltaTracker
    ) {
        if (!HUDManager.isEnabled()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null) {
            return;
        }

        PlayerJournalData data =
                PlayerJournalManager.getPlayerData(
                        minecraft.player.getUUID()
                );

        String path =
                data.hasChosenPath()
                        ? formatName(
                        data.getSelectedPath().name()
                )
                        : "None";

        String rank =
                formatName(
                        SurvivorRankManager
                                .getRank(
                                        SurvivorPointsManager.getPoints(
                                                minecraft.player.getUUID()
                                        )
                                )
                                .name()
                );

        String points =
                String.valueOf(
                        SurvivorPointsManager.getPoints(
                                minecraft.player.getUUID()
                        )
                );

        String title =
                SurvivorTitleManager.getTitle(
                        SurvivorPointsManager.getPoints(
                                minecraft.player.getUUID()
                        )
                );

        String contracts =
                String.valueOf(
                        ContractManager.getActiveContracts(
                                minecraft.player.getUUID()
                        )
                );

        String objective =
                SurvivorObjectiveManager.getCurrentObjective(
                        data
                );

        int x = graphics.guiWidth() - 175;

        graphics.fill(
                x,
                5,
                x + 170,
                130,
                0x80000000
        );

        graphics.text(
                minecraft.font,
                "UHAP V6",
                x + 5,
                10,
                0xFFFFD700
        );

        graphics.text(
                minecraft.font,
                "Path: " + path,
                x + 5,
                25,
                0xFFFFFFFF
        );

        graphics.text(
                minecraft.font,
                "Rank: " + rank,
                x + 5,
                37,
                0xFFFFFFFF
        );

        graphics.text(
                minecraft.font,
                "Title: " + title,
                x + 5,
                49,
                0xFFFFFFFF
        );

        graphics.text(
                minecraft.font,
                "SP: " + points + " | Contracts: " + contracts,
                x + 5,
                61,
                0xFFFFFFFF
        );

        graphics.text(
                minecraft.font,
                "Goal:",
                x + 5,
                85,
                0xFFFFFFFF
        );

        graphics.text(
                minecraft.font,
                objective,
                x + 5,
                100,
                0xFFFFFFFF
        );
    }

    private static String formatName(String text) {

        String lower = text.toLowerCase();

        return Character.toUpperCase(
                lower.charAt(0)
        ) + lower.substring(1);
    }
}