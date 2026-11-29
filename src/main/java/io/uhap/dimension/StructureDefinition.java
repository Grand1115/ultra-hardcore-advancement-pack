package io.uhap.dimension;

public class StructureDefinition {

    private final String id;

    private final int x;
    private final int y;
    private final int z;

    public StructureDefinition(
            String id,
            int x,
            int y,
            int z
    ) {
        this.id = id;

        this.x = x;
        this.y = y;
        this.z = z;
    }

    public String getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }
}