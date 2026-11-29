package io.uhap.survivor;

import java.util.Random;

public final class TrialTimerManager {

    private static final Random RANDOM =
            new Random();

    private static final int[] TRIAL_INTERVALS = {
            20 * 60 * 10,          // 10 minutes
            20 * 60 * 30,          // 30 minutes
            20 * 60 * 60,          // 1 hour
            20 * 60 * 60 * 2,      // 2 hours
            20 * 60 * 60 * 6,      // 6 hours
            20 * 60 * 60 * 12,     // 12 hours
            20 * 60 * 60 * 24,     // 1 day
            20 * 60 * 60 * 48      // 2 days
    };

    private static int countdown =
            TRIAL_INTERVALS[
                    RANDOM.nextInt(
                            TRIAL_INTERVALS.length
                    )
                    ];

    public static void tick() {

        if (countdown > 0) {
            countdown--;
        }
    }

    public static boolean shouldStartTrial() {
        return countdown <= 0;
    }

    public static void resetTimer() {

        countdown =
                TRIAL_INTERVALS[
                        RANDOM.nextInt(
                                TRIAL_INTERVALS.length
                        )
                        ];
    }

    public static int getRemainingTicks() {
        return countdown;
    }

    public static int getRemainingSeconds() {
        return countdown / 20;
    }

    public static int getRemainingMinutes() {
        return getRemainingSeconds() / 60;
    }

    private TrialTimerManager() {
    }
}