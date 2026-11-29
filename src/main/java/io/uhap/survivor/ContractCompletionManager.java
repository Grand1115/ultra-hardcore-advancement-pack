package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.UUID;

public final class ContractCompletionManager {

    public static ContractCompletionResult complete(
            Player player
    ) {

        UUID playerId =
                player.getUUID();

        Contract contract =
                ActiveContractManager.getActiveContract(
                        playerId
                );

        if (contract == null) {
            return null;
        }

        SurvivorProgressResult progressResult =
                SurvivorPointsManager.addPointsWithResult(
                        playerId,
                        contract.rewardPoints()
                );

        if (progressResult.oldRank()
                != progressResult.newRank()) {

            player.sendSystemMessage(
                    Component.literal(
                            "🏆 RANK UP!"
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "New Rank: "
                                    + progressResult.newRank()
                                    .getDisplayName()
                    )
            );

            io.uhap.dimension.LivingWorldManager.handleRankUp(
                    (net.minecraft.server.level.ServerPlayer) player,
                    progressResult.newRank()
            );
        }
        int totalPoints =
                SurvivorPointsManager.getPoints(
                        playerId
                );

        if (totalPoints == 25
                || totalPoints == 50
                || totalPoints == 100
                || totalPoints == 250
                || totalPoints == 500
                || totalPoints == 1000) {

            player.sendSystemMessage(
                    Component.literal(
                            "⭐ SURVIVOR MILESTONE!"
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "You have reached "
                                    + totalPoints
                                    + " Survivor Points!"
                    )
            );
        }

        VillageReputationManager.addReputation(
                playerId,
                10
        );

        switch (contract.tier()) {

            case NOVICE -> {
                player.addItem(
                        new ItemStack(
                                Items.EMERALD,
                                8
                        )
                );
            }

            case APPRENTICE -> {
                player.addItem(
                        new ItemStack(
                                Items.EMERALD,
                                16
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.DIAMOND,
                                1
                        )
                );
            }

            case EXPERT -> {
                player.addItem(
                        new ItemStack(
                                Items.EMERALD,
                                32
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.DIAMOND,
                                4
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.ENCHANTED_BOOK,
                                1
                        )
                );
            }

            case MASTER -> {
                player.addItem(
                        new ItemStack(
                                Items.TOTEM_OF_UNDYING,
                                1
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.DIAMOND,
                                8
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.EMERALD_BLOCK,
                                4
                        )
                );
            }

            case LEGENDARY -> {

                player.addItem(
                        new ItemStack(
                                Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
                                1
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.TOTEM_OF_UNDYING,
                                2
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
                                Items.DIAMOND,
                                32
                        )
                );

                player.addItem(
                        new ItemStack(
                                Items.EMERALD,
                                128
                        )
                );
            }
        }

        CompletedContractManager.completeContract(
                playerId,
                contract
        );

        ContractSealDataManager.removeCharge(
                playerId
        );

        ActiveContractManager.removeActiveContract(
                playerId
        );

        return new ContractCompletionResult(
                contract.name(),
                contract.rewardPoints()
        );
    }

    private ContractCompletionManager() {
    }
}