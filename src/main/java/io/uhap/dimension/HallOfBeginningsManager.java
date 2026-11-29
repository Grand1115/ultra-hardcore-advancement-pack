package io.uhap.dimension;

public class HallOfBeginningsManager {

    public static void initialize() {

        System.out.println(
                "HALL OF BEGINNINGS -> INITIALIZE"
        );

        HallOfBeginningsSpawnPoint.initialize();

        HallOfBeginningsPlatform.generate();

        HallOfBeginningsLayout.generate();

        System.out.println(
                "HALL OF BEGINNINGS -> READY"
        );
    }

    private HallOfBeginningsManager() {
    }
}