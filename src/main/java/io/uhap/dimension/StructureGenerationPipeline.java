package io.uhap.dimension;

public class StructureGenerationPipeline {

    public static void process(
            StructureDefinition structure
    ) {

        System.out.println(
                "GENERATION PIPELINE -> " +
                        structure.getId()
        );

        StructureGenerator.generateStructure(
                structure
        );

        StructurePlacementManager.placeStructure(
                structure
        );

        System.out.println(
                "GENERATION PIPELINE COMPLETE -> " +
                        structure.getId()
        );
    }
}