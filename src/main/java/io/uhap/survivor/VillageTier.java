package io.uhap.survivor;

public enum VillageTier {

    VILLAGE_VISITOR(
            "Village Visitor",
            25
    ),

    VILLAGE_SCHOLAR(
            "Village Scholar",
            100
    ),

    LOCAL_SUPPLIER(
            "Local Supplier",
            250
    ),

    VILLAGE_TYCOON(
            "Village Tycoon",
            500
    ),

    VILLAGE_SUPPLIER(
            "Village Supplier",
            1000
    );

    private final String displayName;
    private final int requiredPoints;

    VillageTier(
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