package io.uhap.survivor;

public final class SurvivorRankManager {

    public static SurvivorRank getRank(int points) {

        SurvivorRank rank =
                SurvivorRank.NOVICE;

        for (SurvivorRank currentRank : SurvivorRank.values()) {

            if (points >= currentRank.getRequiredPoints()) {
                rank = currentRank;
            }
        }

        return rank;
    }

    public static SurvivorRank getNextRank(int points) {

        for (SurvivorRank rank : SurvivorRank.values()) {

            if (points < rank.getRequiredPoints()) {
                return rank;
            }
        }

        return null;
    }

    private SurvivorRankManager() {
    }
}