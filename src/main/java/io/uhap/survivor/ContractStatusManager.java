package io.uhap.survivor;

import java.util.UUID;

public final class ContractStatusManager {

    public static Contract getActiveContract(
            UUID playerId
    ) {
        return ActiveContractManager
                .getActiveContract(
                        playerId
                );
    }

    public static String getStatus(
            UUID playerId
    ) {

        Contract contract =
                getActiveContract(
                        playerId
                );

        if (contract == null) {
            return "No Active Contract";
        }

        return contract.name();
    }

    private ContractStatusManager() {
    }
}
