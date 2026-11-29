package io.uhap.survivor;

import java.util.List;

public final class ContractCommandManager {

    public static String getContractList(
            int points
    ) {

        List<Contract> contracts =
                ContractBoardManager
                        .getAvailableContracts(
                                points
                        );

        StringBuilder builder =
                new StringBuilder();

        builder.append(
                "===== CONTRACT BOARD =====\n\n"
        );

        for (Contract contract : contracts) {

            builder.append(
                    contract.name()
            );

            builder.append("\n");

            builder.append(
                    contract.objective()
            );

            builder.append("\n");

            builder.append(
                    "Reward: "
            );

            builder.append(
                    contract.rewardPoints()
            );

            builder.append(
                    " Survivor Points"
            );

            builder.append(
                    "\n\n"
            );
        }

        return builder.toString();
    }

    private ContractCommandManager() {
    }
}