package io.uhap.dimension;

public class ExplorerMonument1Blueprint {

    public static StructureBlueprint create() {

        StructureBlueprint blueprint =
                new StructureBlueprint();

        blueprint.addBlock(
                0,
                0,
                0,
                "minecraft:stone_bricks"
        );

        blueprint.addBlock(
                0,
                1,
                0,
                "minecraft:stone_bricks"
        );

        blueprint.addBlock(
                0,
                2,
                0,
                "minecraft:stone_bricks"
        );

        blueprint.addBlock(
                0,
                3,
                0,
                "minecraft:emerald_block"
        );

        return blueprint;
    }
}