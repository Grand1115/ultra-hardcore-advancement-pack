package io.uhap.survivor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public final class ContractTierSelectionManager {

    private static final Random RANDOM =
            new Random();

    public static Contract getRandomContract(
            UUID playerId,
            ContractTier tier
    ) {

        List<Contract> available =
                new ArrayList<>();

        for (Contract contract :
                ContractRegistry.getContracts()) {

            if (contract.tier() != tier) {
                continue;
            }

            if (CompletedContractManager.hasCompleted(
                    playerId,
                    contract
            )) {
                continue;
            }

            available.add(contract);
        }

        if (available.isEmpty()) {
            return null;
        }

        for (Contract contract : available) {

            if (contract.name().equals(
                    "Zombie Slayer"
            )) {
                return contract;
            }
        }

        return available.get(0);
    }

    private ContractTierSelectionManager() {
    }
}