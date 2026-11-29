package io.uhap.survivor;

import java.util.List;

public final class ContractBoardManager {

    public static List<Contract> getAvailableContracts(
            int points
    ) {

        ContractTier tier =
                ContractTierManager.getTier(
                        points
                );

        return ContractRegistry.getContracts()
                .stream()
                .filter(contract ->
                        contract.tier().ordinal()
                                <= tier.ordinal()
                )
                .toList();
    }

    private ContractBoardManager() {
    }
}