package io.uhap.survivor;

public enum ContractTier {

    NOVICE(
            "Novice Contract",
            0
    ),

    APPRENTICE(
            "Apprentice Contract",
            25
    ),

    EXPERT(
            "Expert Contract",
            100
    ),

    MASTER(
            "Master Contract",
            250
    ),

    LEGENDARY(
            "Legendary Contract",
            500
    );

    private final String displayName;
    private final int requiredPoints;

    ContractTier(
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