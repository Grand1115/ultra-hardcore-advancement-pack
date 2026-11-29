package io.uhap.dimension;

public class HallOfBeginningsPlatform {

    public static final int MIN_X = -10;
    public static final int MAX_X = 10;

    public static final int MIN_Z = -10;
    public static final int MAX_Z = 10;

    public static final int Y = 64;

    public static void generate() {

        System.out.println(
                "HALL OF BEGINNINGS PLATFORM -> GENERATE"
        );

        for (int x = MIN_X; x <= MAX_X; x++) {

            for (int z = MIN_Z; z <= MAX_Z; z++) {

                System.out.println(
                        "PLACE PLATFORM BLOCK -> X:" +
                                x +
                                " Y:" +
                                Y +
                                " Z:" +
                                z
                );
            }
        }

        System.out.println(
                "HALL OF BEGINNINGS PLATFORM -> COMPLETE"
        );
    }

    private HallOfBeginningsPlatform() {
    }
}