package io.uhap.item;

import io.uhap.survivor.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class CommonContractSealItem extends Item {

    public CommonContractSealItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(
            Level level,
            Player player,
            InteractionHand hand
    ) {

        if (!level.isClientSide()) {

            if (ActiveContractManager.getActiveContract(
                    player.getUUID()
            ) != null) {

                player.sendSystemMessage(
                        Component.literal(
                                "You already have an active contract."
                        )
                );

                return InteractionResult.SUCCESS;
            }

            Contract contract =
                    ContractTierSelectionManager.getRandomContract(
                            player.getUUID(),
                            ContractTier.NOVICE
                    );

            if (contract == null) {

                player.sendSystemMessage(
                        Component.literal(
                                "No contracts available."
                        )
                );

                return InteractionResult.SUCCESS;
            }

            ActiveContractManager.setActiveContract(
                    player.getUUID(),
                    contract
            );

            player.sendSystemMessage(
                    Component.literal("=== New Contract ===")
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Contract: " + contract.name()
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Objective: " + contract.objective()
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "Reward: "
                                    + contract.rewardPoints()
                                    + " Survivor Points"
                    )
            );

            ContractSealDataManager.setCharges(
                    player.getUUID(),
                    2
            );
        }

        return InteractionResult.SUCCESS;
    }
}