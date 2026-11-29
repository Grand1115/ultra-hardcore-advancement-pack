package io.uhap.item;

import io.uhap.survivor.ActiveContractManager;
import io.uhap.survivor.Contract;
import io.uhap.survivor.ContractCompletionManager;
import io.uhap.survivor.ContractCompletionResult;
import io.uhap.survivor.ContractRequirementManager;
import io.uhap.survivor.ContractSelectionManager;
import io.uhap.survivor.SurvivorPointsManager;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class VillageContractItem extends Item {

    public VillageContractItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(
            Level level,
            Player player,
            InteractionHand hand
    ) {

        if (!level.isClientSide()) {

            Contract contract =
                    ActiveContractManager.getActiveContract(
                            player.getUUID()
                    );

            if (contract == null) {

                Contract newContract =
                        ContractSelectionManager.getRandomContract(
                                player.getUUID(),
                                SurvivorPointsManager.getPoints(
                                        player.getUUID()
                                )
                        );

                if (newContract == null) {

                    player.sendSystemMessage(
                            Component.literal(
                                    "No contracts available."
                            )
                    );

                    return InteractionResult.SUCCESS;
                }

                ActiveContractManager.setActiveContract(
                        player.getUUID(),
                        newContract
                );

                player.sendSystemMessage(
                        Component.literal(
                                "=== New Village Contract ==="
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Contract: "
                                        + newContract.name()
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Objective: "
                                        + newContract.objective()
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Reward: "
                                        + newContract.rewardPoints()
                                        + " Survivor Points"
                        )
                );

                return InteractionResult.SUCCESS;
            }

            if (ContractRequirementManager.canComplete(
                    player,
                    contract
            )) {

                ContractCompletionResult result =
                        ContractCompletionManager.complete(
                                player
                        );

                if (result != null) {

                    player.sendSystemMessage(
                            Component.literal(
                                    "Completed Contract: "
                                            + result.contractName()
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "+"
                                            + result.rewardPoints()
                                            + " Survivor Points"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "Find another contract to continue."
                            )
                    );

                    return InteractionResult.SUCCESS;
                }
            }

            player.sendSystemMessage(
                    Component.literal(
                            "=== Village Contract ==="
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Status: ACTIVE"
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Contract: "
                                    + contract.name()
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Objective: "
                                    + contract.objective()
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Reward: "
                                    + contract.rewardPoints()
                                    + " Survivor Points"
                    )
            );
        }

        return InteractionResult.SUCCESS;
    }
}