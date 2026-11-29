package io.uhap.survivor;

public enum SurvivorPath {

    WARRIOR(
            "Warrior",
            "Combat, raids and boss progression"
    ),

    MINER(
            "Miner",
            "Mining, ores and resource gathering"
    ),

    FARMER(
            "Farmer",
            "Farming, breeding and village support"
    ),

    EXPLORER(
            "Explorer",
            "Structures, dimensions and discovery"
    ),

    TRADER(
            "Trader",
            "Villagers, reputation and commerce"
    );

    private final String displayName;
    private final String description;

    SurvivorPath(
            String displayName,
            String description
    ) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}