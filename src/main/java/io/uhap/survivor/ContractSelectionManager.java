package io.uhap.survivor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public final class ContractSelectionManager {

    private static final Random RANDOM =
            new Random();

    public static Contract getRandomContract(
            UUID playerId,
            int points
    ) {

        List<Contract> available =
                new ArrayList<>(
                        ContractBoardManager
                                .getAvailableContracts(
                                        points
                                )
                );

        Contract active =
                ActiveContractManager
                        .getActiveContract(
                                playerId
                        );

        available.removeIf(contract ->
                CompletedContractManager.hasCompleted(
                        playerId,
                        contract
                )
        );

        if (active != null) {
            available.removeIf(contract ->
                    contract.name().equals(
                            active.name()
                    )
            );
        }

        if (available.isEmpty()) {
            return null;
        }

        return available.get(
                RANDOM.nextInt(
                        available.size()
                )
        );
    }

    private ContractSelectionManager() {
    }
}