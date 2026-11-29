package io.uhap.journal;
import io.uhap.survivor.SurvivorTrialManager;
import io.uhap.dimension.DimensionEngineManager;
import io.uhap.dimension.StructureUnlockManager;
import io.uhap.survivor.ActiveContractManager;
import io.uhap.survivor.Contract;
import io.uhap.survivor.ContractCompletionManager;
import io.uhap.survivor.ContractCompletionResult;
import io.uhap.survivor.ContractRequirementManager;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import io.uhap.journal.PathAdvancementManager;
public class AdvancementTracker
{
    public static void onAdvancementCompleted(
            ServerPlayer player,
            String advancementId
    )
    {
        System.out.println(
                "HUD UPDATE -> advancement completed"
        );

        PlayerJournalData data =
                PlayerJournalManager.getPlayerData(
                        player.getUUID()
                );

        int currentCount =
                data.getProgress().getAdvancementCount();

        PlayerJournalManager.updateAdvancementCount(
                player.getUUID(),
                currentCount + 1
        );

        data =
                PlayerJournalManager.getPlayerData(
                        player.getUUID()
                );

        data.getProgress()
                .addCompletedAdvancement(
                        advancementId
                );

        if (data.hasChosenPath()) {

            boolean pathComplete = true;

            for (String pathAdvancement :
                    PathAdvancementManager.getAdvancements(
                            data.getSelectedPath()
                    )) {

                if (!data.getProgress().hasCompletedAdvancement(
                        pathAdvancement
                )) {

                    pathComplete = false;
                    break;
                }
            }

            if (pathComplete) {

                player.sendSystemMessage(
                        Component.literal(
                                "🏆 PATH COMPLETE!"
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "You have completed the "
                                        + data.getSelectedPath().name()
                                        + " Path."
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Use /choosepath to begin a new Survivor Path."
                        )
                );

                data.setSelectedPath(null);
            }
        }

        System.out.println(
                data.getProgress()
                        .getCompletedAdvancements()
        );

        System.out.println(
                "UHAP ADVANCEMENT -> " + advancementId
        );

        if (advancementId.equals(
                "uhap:legend_among_survivors"
        )) {

            SurvivorTrialManager.startTrial(
                    player
            );
        }

        DimensionEngineManager.processProgression(
                data
        );

        StructureUnlockManager.processUnlocks(
                data
        );

        Contract contract =
                ActiveContractManager.getActiveContract(
                        player.getUUID()
                );

        if (contract != null)
        {
            if (ContractRequirementManager.canComplete(
                    player,
                    contract
            ))
            {
                ContractCompletionResult result =
                        ContractCompletionManager.complete(
                                player
                        );

                if (result != null)
                {
                    player.sendSystemMessage(
                            Component.literal(
                                    "Completed Contract: "
                                            + result.contractName()
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "+"
                                            + result.rewardPoints()
                                            + " Survivor Points"
                            )
                    );
                }
            }
        }

        System.out.println(
                "DIMENSION ENGINE -> Progression Processed"
        );
    }
}