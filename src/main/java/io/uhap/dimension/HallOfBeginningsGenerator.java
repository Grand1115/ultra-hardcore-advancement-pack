package io.uhap.dimension;

public class HallOfBeginningsGenerator {

    public static final int SPAWN_X = 0;
    public static final int SPAWN_Y = 64;
    public static final int SPAWN_Z = 0;

    public static void generate() {

        System.out.println(
                "HALL OF BEGINNINGS -> GENERATE"
        );

        System.out.println(
                "CENTER -> X:" +
                        SPAWN_X +
                        " Y:" +
                        SPAWN_Y +
                        " Z:" +
                        SPAWN_Z
        );
    }

    private HallOfBeginningsGenerator() {
    }
}