package io.uhap.survivor;

public record Contract(
        String name,
        String objective,
        ContractTier tier,
        int rewardPoints
) {
}