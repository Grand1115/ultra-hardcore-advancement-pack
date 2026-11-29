package io.uhap.dimension;

import java.util.ArrayList;
import java.util.List;

public class StructureBlueprint {

    private final List<BlueprintBlock> blocks =
            new ArrayList<>();

    public void addBlock(
            int x,
            int y,
            int z,
            String blockId
    ) {

        blocks.add(
                new BlueprintBlock(
                        x,
                        y,
                        z,
                        blockId
                )
        );
    }

    public List<BlueprintBlock> getBlocks() {
        return blocks;
    }

    public static class BlueprintBlock {

        private final int x;
        private final int y;
        private final int z;

        private final String blockId;

        public BlueprintBlock(
                int x,
                int y,
                int z,
                String blockId
        ) {

            this.x = x;
            this.y = y;
            this.z = z;

            this.blockId = blockId;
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

        public String getBlockId() {
            return blockId;
        }
    }
}