package io.uhap.survivor;
import io.uhap.journal.PlayerJournalManager;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public final class TrialTimerTickEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    if (SurvivorTrialManager.getTrialGiant() != null) {
                        return;
                    }

                    if (UndeadTrialManager.isActive()) {
                        return;
                    }

                    if (SpiderTrialManager.isActive()) {
                        return;
                    }

                    if (HunterTrialManager.isActive()) {
                        return;
                    }

                    if (RavagerTrialManager.isActive()) {
                        return;
                    }

                    if (GuardianTrialManager.isActive()) {
                        return;
                    }

                    if (PhantomTrialManager.isActive()) {
                        return;
                    }

                    if (BlazeTrialManager.isActive()) {
                        return;
                    }

                    if (CreeperTrialManager.isActive()) {
                        return;
                    }

                    if (EndermanTrialManager.isActive()) {
                        return;
                    }

                    if (WitchTrialManager.isActive()) {
                        return;
                    }

                    if (PiglinTrialManager.isActive()) {
                        return;
                    }

                    if (UltimateTrialManager.isActive()) {
                        return;
                    }

                    if (EvokerTrialManager.isActive()) {
                        return;
                    }

                    if (DrownedTrialManager.isActive()) {
                        return;
                    }

                    if (HuskTrialManager.isActive()) {
                        return;
                    }

                    if (StrayTrialManager.isActive()) {
                        return;
                    }

                    if (EndermiteTrialManager.isActive()) {
                        return;
                    }

                    if (VindicatorTrialManager.isActive()) {
                        return;
                    }

                    if (BoggedTrialManager.isActive()) {
                        return;
                    }

                    TrialTimerManager.tick();

                    if (!TrialTimerManager.shouldStartTrial()) {
                        return;
                    }

                    for (ServerPlayer player
                            : server.getPlayerList().getPlayers()) {

                        if (!PlayerJournalManager.hasCompletedAdvancement(
                                player.getUUID(),
                                "uhap:legend_among_survivors"
                        )) {
                            continue;
                        }

                        TrialSelectionManager.startRandomTrial(
                                player
                        );
                    }

                    TrialTimerManager.resetTimer();
                }
        );
    }

    private TrialTimerTickEvents() {
    }
}