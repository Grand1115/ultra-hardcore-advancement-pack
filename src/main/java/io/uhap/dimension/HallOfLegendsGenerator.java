package io.uhap.dimension;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;

public final class HallOfLegendsGenerator {

    public static final int CENTER_X = 0;
    public static final int CENTER_Y = 250;
    public static final int CENTER_Z = 0;

    public static void generate(
            ServerLevel level
    ) {

        int radius = 50;

        for (int x = -radius; x <= radius; x++) {

            for (int z = -radius; z <= radius; z++) {

                double distance =
                        Math.sqrt(
                                (x * x)
                                        + (z * z)
                        );

                double edgeVariation =
                        Math.sin(x * 0.15)
                                + Math.cos(z * 0.15);

                double islandRadius =
                        radius
                                + (edgeVariation * 6);

                if (distance > islandRadius) {
                    continue;
                }

                int thickness =
                        (int) (
                                35
                                        - ((distance / islandRadius) * 30)
                        );

                for (int y = 0; y <= thickness; y++) {

                    BlockPos pos =
                            new BlockPos(
                                    CENTER_X + x,
                                    CENTER_Y - y,
                                    CENTER_Z + z
                            );

                    if (y == 0) {

                        level.setBlock(
                                pos,
                                Blocks.GRASS_BLOCK.defaultBlockState(),
                                3
                        );

                    } else {

                        level.setBlock(
                                pos,
                                Blocks.STONE.defaultBlockState(),
                                3
                        );
                    }
                }
            }
        }

        for (int i = 0; i < 25; i++) {

            int rockX =
                    CENTER_X
                            + (int)(Math.random() * 120)
                            - 60;

            int rockZ =
                    CENTER_Z
                            + (int)(Math.random() * 120)
                            - 60;

            int rockY =
                    CENTER_Y
                            - 30
                            - (int)(Math.random() * 25);

            for (int rx = -3; rx <= 3; rx++) {

                for (int rz = -3; rz <= 3; rz++) {

                    for (int ry = -3; ry <= 3; ry++) {

                        double distanceToCenter =
                                Math.sqrt(
                                        rx * rx
                                                + ry * ry
                                                + rz * rz
                                );

                        if (distanceToCenter > 3) {
                            continue;
                        }

                        level.setBlock(
                                new BlockPos(
                                        rockX + rx,
                                        rockY + ry,
                                        rockZ + rz
                                ),
                                Blocks.STONE.defaultBlockState(),
                                3
                        );
                    }
                }
            }
        }

        for (int x = -40; x <= 40; x++) {

            for (int z = -40; z <= 40; z++) {

                level.setBlock(
                        new BlockPos(
                                CENTER_X + x,
                                CENTER_Y + 1,
                                CENTER_Z + z
                        ),
                        Blocks.POLISHED_ANDESITE.defaultBlockState(),
                        3
                );
            }
        }

        for (int x = -45; x <= 45; x++) {

            level.setBlock(
                    new BlockPos(
                            CENTER_X + x,
                            CENTER_Y + 2,
                            CENTER_Z - 45
                    ),
                    Blocks.STONE_BRICKS.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + x,
                            CENTER_Y + 2,
                            CENTER_Z + 45
                    ),
                    Blocks.STONE_BRICKS.defaultBlockState(),
                    3
            );
        }

        for (int z = -45; z <= 45; z++) {

            level.setBlock(
                    new BlockPos(
                            CENTER_X - 45,
                            CENTER_Y + 2,
                            CENTER_Z + z
                    ),
                    Blocks.STONE_BRICKS.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + 45,
                            CENTER_Y + 2,
                            CENTER_Z + z
                    ),
                    Blocks.STONE_BRICKS.defaultBlockState(),
                    3
            );
        }

        for (int y = 3; y <= 25; y++) {

            level.setBlock(
                    new BlockPos(
                            CENTER_X - 35,
                            CENTER_Y + y,
                            CENTER_Z - 35
                    ),
                    Blocks.POLISHED_ANDESITE.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + 35,
                            CENTER_Y + y,
                            CENTER_Z - 35
                    ),
                    Blocks.POLISHED_ANDESITE.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X - 35,
                            CENTER_Y + y,
                            CENTER_Z + 35
                    ),
                    Blocks.POLISHED_ANDESITE.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + 35,
                            CENTER_Y + y,
                            CENTER_Z + 35
                    ),
                    Blocks.POLISHED_ANDESITE.defaultBlockState(),
                    3
            );
        }

        for (int x = -15; x <= 15; x++) {

            for (int z = -15; z <= 15; z++) {

                for (int y = 3; y <= 8; y++) {

                    level.setBlock(
                            new BlockPos(
                                    CENTER_X + x,
                                    CENTER_Y + y,
                                    CENTER_Z + z
                            ),
                            Blocks.STONE_BRICKS.defaultBlockState(),
                            3
                    );
                }
            }
        }

        for (int step = 0; step < 20; step++) {

            for (int width = -12; width <= 12; width++) {

                level.setBlock(
                        new BlockPos(
                                CENTER_X + width,
                                CENTER_Y + 3 + step,
                                CENTER_Z - 30 + step
                        ),
                        Blocks.STONE_BRICKS.defaultBlockState(),
                        3
                );
            }
        }

        // Main Hall

        for (int x = -30; x <= 30; x++) {

            for (int z = -20; z <= 20; z++) {

                for (int y = 8; y <= 40; y++) {

                    boolean wall =
                            x == -30
                                    || x == 30
                                    || z == -20
                                    || z == 20;

                    if (!wall) {
                        continue;
                    }

                    level.setBlock(
                            new BlockPos(
                                    CENTER_X + x,
                                    CENTER_Y + y,
                                    CENTER_Z + z
                            ),
                            Blocks.STONE_BRICKS.defaultBlockState(),
                            3
                    );
                }
            }
        }

        for (int x = -32; x <= 32; x++) {

            for (int z = -22; z <= 22; z++) {

                level.setBlock(
                        new BlockPos(
                                CENTER_X + x,
                                CENTER_Y + 41,
                                CENTER_Z + z
                        ),
                        Blocks.STONE_BRICKS.defaultBlockState(),
                        3
                );
            }
        }



        for (int y = 8; y <= 30; y++) {

            for (int x = -10; x <= 10; x++) {

                for (int z = -20; z <= -16; z++) {

                    level.setBlock(
                            new BlockPos(
                                    CENTER_X + x,
                                    CENTER_Y + y,
                                    CENTER_Z + z
                            ),
                            Blocks.AIR.defaultBlockState(),
                            3
                    );
                }
            }
        }

        for (int y = 8; y <= 38; y++) {

            level.setBlock(
                    new BlockPos(
                            CENTER_X - 18,
                            CENTER_Y + y,
                            CENTER_Z - 18
                    ),
                    Blocks.QUARTZ_PILLAR.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X - 6,
                            CENTER_Y + y,
                            CENTER_Z - 18
                    ),
                    Blocks.QUARTZ_PILLAR.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + 6,
                            CENTER_Y + y,
                            CENTER_Z - 18
                    ),
                    Blocks.QUARTZ_PILLAR.defaultBlockState(),
                    3
            );

            level.setBlock(
                    new BlockPos(
                            CENTER_X + 18,
                            CENTER_Y + y,
                            CENTER_Z - 18
                    ),
                    Blocks.QUARTZ_PILLAR.defaultBlockState(),
                    3
            );
        }

        for (int x = -18; x <= 18; x++) {

            level.setBlock(
                    new BlockPos(
                            CENTER_X + x,
                            CENTER_Y + 39,
                            CENTER_Z - 18
                    ),
                    Blocks.CHISELED_STONE_BRICKS.defaultBlockState(),
                    3
            );
        }

        System.out.println(
                "HALL OF LEGENDS ISLAND -> GENERATED"
        );
    }

    private HallOfLegendsGenerator() {
    }
}