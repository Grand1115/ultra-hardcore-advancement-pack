package io.uhap.journal;

public class RankManager {

    public static void promote(PlayerJournalData data) {

        switch (data.getRank()) {

            case NOVICE ->
                    data.setRank(SurvivorRank.SURVIVOR);

            case SURVIVOR ->
                    data.setRank(SurvivorRank.ADVENTURER);

            case ADVENTURER ->
                    data.setRank(SurvivorRank.CHAMPION);

            case CHAMPION ->
                    data.setRank(SurvivorRank.LEGEND);

            case LEGEND -> {
            }
        }
    }
}