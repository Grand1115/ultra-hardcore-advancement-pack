package io.uhap.dimension;

public class HallOfBeginningsSpawnPoint {

    public static final int X = 0;
    public static final int Y = 64;
    public static final int Z = 0;

    public static void initialize() {

        System.out.println(
                "HALL OF BEGINNINGS SPAWN -> X:" +
                        X +
                        " Y:" +
                        Y +
                        " Z:" +
                        Z
        );
    }

    private HallOfBeginningsSpawnPoint() {
    }
}