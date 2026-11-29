package io.uhap.dimension;

public class HallOfBeginningsLayout {

    public static final int CENTER_X = 0;
    public static final int CENTER_Y = 64;
    public static final int CENTER_Z = 0;

    public static final int WARRIOR_X = 0;
    public static final int WARRIOR_Z = -30;

    public static final int MINER_X = 30;
    public static final int MINER_Z = 0;

    public static final int FARMER_X = 0;
    public static final int FARMER_Z = 30;

    public static final int EXPLORER_X = -30;
    public static final int EXPLORER_Z = 0;

    public static final int TRADER_X = 30;
    public static final int TRADER_Z = 30;

    public static void generate() {

        System.out.println(
                "HALL OF BEGINNINGS LAYOUT -> GENERATED"
        );

        System.out.println(
                "CENTER -> X:" +
                        CENTER_X +
                        " Y:" +
                        CENTER_Y +
                        " Z:" +
                        CENTER_Z
        );

        System.out.println(
                "WARRIOR DISTRICT -> X:" +
                        WARRIOR_X +
                        " Z:" +
                        WARRIOR_Z
        );

        System.out.println(
                "MINER DISTRICT -> X:" +
                        MINER_X +
                        " Z:" +
                        MINER_Z
        );

        System.out.println(
                "FARMER DISTRICT -> X:" +
                        FARMER_X +
                        " Z:" +
                        FARMER_Z
        );

        System.out.println(
                "EXPLORER DISTRICT -> X:" +
                        EXPLORER_X +
                        " Z:" +
                        EXPLORER_Z
        );

        System.out.println(
                "TRADER DISTRICT -> X:" +
                        TRADER_X +
                        " Z:" +
                        TRADER_Z
        );
    }

    private HallOfBeginningsLayout() {
    }
}