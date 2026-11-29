package io.uhap.survivor;

import java.util.UUID;

public final class ContractAcceptanceManager {

    public static Contract acceptFirst(
            UUID playerId,
            int points
    ) {

        if (ActiveContractManager.getActiveContract(
                playerId
        ) != null) {

            return null;
        }

        Contract contract =
                ContractSelectionManager
                        .getRandomContract(
                                playerId,
                                points
                        );

        if (contract == null) {
            return null;
        }

        ActiveContractManager.setActiveContract(
                playerId,
                contract
        );

        return contract;
    }

    private ContractAcceptanceManager() {
    }
}