package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class ContractCheckManager {

    public static void check(ServerPlayer player) {

        Contract contract =
                ActiveContractManager.getActiveContract(
                        player.getUUID()
                );

        if (contract == null) {
            return;
        }

        if (!ContractRequirementManager.canComplete(
                player,
                contract
        )) {
            return;
        }

        ContractCompletionResult result =
                ContractCompletionManager.complete(
                        player
                );

        if (result == null) {
            return;
        }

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
    }

    private ContractCheckManager() {
    }
}