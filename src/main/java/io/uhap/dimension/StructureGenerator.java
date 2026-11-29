package io.uhap.dimension;

public class StructureGenerator {

    public static void generateStructure(
            StructureDefinition structure
    ) {

        System.out.println(
                "STRUCTURE GENERATOR -> " +
                        structure.getId()
        );

        System.out.println(
                "LOCATION -> X:" +
                        structure.getX() +
                        " Y:" +
                        structure.getY() +
                        " Z:" +
                        structure.getZ()
        );
    }
}