package io.uhap.dimension;

public class StructurePlacementManager {

    public static void placeStructure(
            StructureDefinition structure
    ) {

        System.out.println(
                "STRUCTURE PLACEMENT -> " +
                        structure.getId()
        );

        System.out.println(
                "PLACED AT -> X:" +
                        structure.getX() +
                        " Y:" +
                        structure.getY() +
                        " Z:" +
                        structure.getZ()
        );
    }
}