package io.uhap.journal;

public class RankProgress {

    public static int getNextRankRequirement(SurvivorRank rank) {

        return switch (rank) {

            case NOVICE -> 25;
            case SURVIVOR -> 50;
            case ADVENTURER -> 100;
            case CHAMPION -> 200;
            case LEGEND -> 200;
        };
    }
}