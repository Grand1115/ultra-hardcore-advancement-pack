package io.uhap.dimension;

public class MonumentGenerationManager {

    public static void generateExplorerMonument1() {

        System.out.println(
                "MONUMENT GENERATION -> Explorer Monument I"
        );

        StructureDefinition structure =
                StructureRegistry.EXPLORER_MONUMENT_I;

        ExplorerMonumentPlacementManager.generateExplorerMonument1(
                structure
        );

        System.out.println(
                "MONUMENT GENERATION COMPLETE -> Explorer Monument I"
        );
    }
}