package io.uhap.dimension;

public class PlayerDimensionData {

    private final DimensionUnlockData unlockData =
            new DimensionUnlockData();

    private int generatedStructures = 0;

    public DimensionUnlockData getUnlockData() {
        return unlockData;
    }

    public int getGeneratedStructures() {
        return generatedStructures;
    }

    public void incrementGeneratedStructures() {
        generatedStructures++;
    }
}