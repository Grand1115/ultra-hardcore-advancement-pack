package io.uhap.journal;

public class AdvancementRankManager {

    public SurvivorRank calculateRank(int advancementCount) {

        if (advancementCount >= 200) {
            return SurvivorRank.LEGEND;
        }

        if (advancementCount >= 100) {
            return SurvivorRank.CHAMPION;
        }

        if (advancementCount >= 50) {
            return SurvivorRank.ADVENTURER;
        }

        if (advancementCount >= 25) {
            return SurvivorRank.SURVIVOR;
        }

        return SurvivorRank.NOVICE;
    }
}