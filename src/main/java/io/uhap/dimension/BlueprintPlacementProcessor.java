package io.uhap.dimension;

public class BlueprintPlacementProcessor {

    public static void process(
            StructureBlueprint blueprint,
            StructureDefinition structure
    ) {

        System.out.println(
                "BLUEPRINT PROCESSOR -> " +
                        structure.getId()
        );

        for (StructureBlueprint.BlueprintBlock block
                : blueprint.getBlocks()) {

            System.out.println(
                    "BLOCK -> " +
                            block.getBlockId() +
                            " X:" +
                            (structure.getX() + block.getX()) +
                            " Y:" +
                            (structure.getY() + block.getY()) +
                            " Z:" +
                            (structure.getZ() + block.getZ())
            );
        }
    }
}