package io.uhap.survivor;

import java.util.UUID;

public final class ContractExecutionManager {

    public static ContractRewardResult complete(
            UUID playerId
    ) {

        Contract contract =
                ActiveContractManager
                        .getActiveContract(
                                playerId
                        );

        if (contract == null) {
            return null;
        }

        SurvivorPointsManager.addPoints(
                playerId,
                contract.rewardPoints()
        );

        return new ContractRewardResult(
                contract,
                contract.rewardPoints()
        );
    }

    private ContractExecutionManager() {
    }
}