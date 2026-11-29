package io.uhap.survivor;

public record SurvivorProgressResult(
        SurvivorRank oldRank,
        SurvivorRank newRank
) {
}