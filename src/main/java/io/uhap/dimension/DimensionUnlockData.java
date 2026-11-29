package io.uhap.dimension;

import java.util.HashSet;
import java.util.Set;

public class DimensionUnlockData {

    private final Set<String> unlockedStructures =
            new HashSet<>();

    public boolean isUnlocked(
            String structureId
    ) {
        return unlockedStructures.contains(
                structureId
        );
    }

    public void unlock(
            String structureId
    ) {
        unlockedStructures.add(
                structureId
        );
    }

    public Set<String> getUnlockedStructures() {
        return unlockedStructures;
    }
}
