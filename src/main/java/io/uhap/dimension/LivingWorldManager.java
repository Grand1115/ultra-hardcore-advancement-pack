package io.uhap.dimension;

import io.uhap.survivor.SurvivorRank;
import io.uhap.survivor.VillageReputationManager;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class LivingWorldManager {

    public static void handleRankUp(
            ServerPlayer player,
            SurvivorRank rank
    ) {

        switch (rank) {

            case APPRENTICE -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        5
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Nearby villages begin to recognise your efforts."
                        )
                );
            }

            case EXPERIENCED -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        10
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Tales of your adventures spread between villages."
                        )
                );
            }

            case VETERAN -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        20
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Villagers speak highly of your achievements."
                        )
                );
            }

            case ELITE -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        30
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Your deeds are becoming known across the land."
                        )
                );
            }

            case MASTER -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        50
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Stories of your accomplishments travel far and wide."
                        )
                );
            }

            case LEGENDARY -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        75
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 Songs are sung about your legendary achievements."
                        )
                );
            }

            case ULTIMATE -> {
                VillageReputationManager.addReputation(
                        player.getUUID(),
                        100
                );

                player.sendSystemMessage(
                        Component.literal(
                                "🌍 You have become the Ultimate Survivor. The entire world knows your name."
                        )
                );
            }

            default -> {
            }
        }
    }

    private LivingWorldManager() {
    }
}