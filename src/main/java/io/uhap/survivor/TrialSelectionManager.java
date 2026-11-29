package io.uhap.survivor;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Random;

public final class TrialSelectionManager {

    private static final Random RANDOM =
            new Random();

    public static void startRandomTrial(
            ServerPlayer player
    ) {

        int trial =
                RANDOM.nextInt(21);

        player.sendSystemMessage(
                Component.literal(
                        "⚡ A Survivor Trial Begins ⚡"
                )
        );

        player.sendSystemMessage(
                Component.literal(
                        "Dark clouds gather..."
                )
        );

        switch (trial) {

            case 0 -> SurvivorTrialManager.startTrial(
                    player
            );

            case 1 -> UndeadTrialManager.startTrial(
                    player
            );

            case 2 -> SpiderTrialManager.startTrial(
                    player
            );

            case 3 -> StormTrialManager.startTrial(
                    player
            );

            case 4 -> HunterTrialManager.startTrial(
                    player
            );

            case 5 -> RavagerTrialManager.startTrial(
                    player
            );

            case 6 -> GuardianTrialManager.startTrial(
                    player
            );

            case 7 -> PhantomTrialManager.startTrial(
                    player
            );

            case 8 -> BlazeTrialManager.startTrial(
                    player
            );

            case 9 -> CreeperTrialManager.startTrial(
                    player
            );

            case 10 -> EndermanTrialManager.startTrial(
                    player
            );

            case 11 -> WitchTrialManager.startTrial(
                    player
            );

            case 12 -> PiglinTrialManager.startTrial(
                    player
            );

            case 13 -> UltimateTrialManager.startTrial(
                    player
            );

            case 14 -> EvokerTrialManager.startTrial(
                    player
            );

            case 15 -> DrownedTrialManager.startTrial(
                    player
            );

            case 16 -> HuskTrialManager.startTrial(
                    player
            );

            case 17 -> StrayTrialManager.startTrial(
                    player
            );

            case 18 -> EndermiteTrialManager.startTrial(
                    player
            );

            case 19 -> VindicatorTrialManager.startTrial(
                    player
            );

            case 20 -> BoggedTrialManager.startTrial(
                    player
            );
        }
    }

    private TrialSelectionManager() {
    }
}