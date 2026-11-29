package io.uhap.survivor;

public final class ContractTierManager {

    public static ContractTier getTier(
            int points
    ) {

        ContractTier result =
                ContractTier.NOVICE;

        for (ContractTier tier
                : ContractTier.values()) {

            if (points >= tier.getRequiredPoints()) {
                result = tier;
            }
        }

        return result;
    }

    private ContractTierManager() {
    }
}