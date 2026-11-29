package io.uhap.dimension;

public class ExplorerMonumentPlacementManager {

    public static void generateExplorerMonument1(
            StructureDefinition structure
    ) {

        StructureBlueprint blueprint =
                ExplorerMonument1Blueprint.create();

        BlueprintPlacementProcessor.process(
                blueprint,
                structure
        );

        System.out.println(
                "EXPLORER MONUMENT I GENERATED"
        );
    }
}