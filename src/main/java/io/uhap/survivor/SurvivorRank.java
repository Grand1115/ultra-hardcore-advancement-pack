package io.uhap.survivor;

public enum SurvivorRank {

    NOVICE("Novice Survivor", 0),
    APPRENTICE("Apprentice Survivor", 10),
    EXPERIENCED("Experienced Survivor", 25),
    VETERAN("Veteran Survivor", 50),
    ELITE("Elite Survivor", 100),
    MASTER("Master Survivor", 250),
    LEGENDARY("Legendary Survivor", 500),
    ULTIMATE("Ultimate Survivor", 1000);

    private final String displayName;
    private final int requiredPoints;

    SurvivorRank(
            String displayName,
            int requiredPoints
    ) {
        this.displayName = displayName;
        this.requiredPoints = requiredPoints;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getRequiredPoints() {
        return requiredPoints;
    }
}