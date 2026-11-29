package io.uhap.survivor;

public final class ContractRewardManager {

    public static int getReward(
            ContractTier tier
    ) {

        return switch (tier) {

            case NOVICE -> 10;

            case APPRENTICE -> 25;

            case EXPERT -> 50;

            case MASTER -> 100;

            case LEGENDARY -> 250;
        };
    }

    private ContractRewardManager() {
    }
}