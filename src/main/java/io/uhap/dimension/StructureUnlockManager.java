package io.uhap.dimension;

import io.uhap.journal.PlayerJournalData;

public class StructureUnlockManager {

    public static void processUnlocks(
            PlayerJournalData data
    ) {

        if (!data.hasChosenPath()) {
            return;
        }

        switch (data.getSelectedPath()) {

            case WARRIOR -> processWarriorUnlocks(data);

            case MINER -> processMinerUnlocks(data);

            case FARMER -> processFarmerUnlocks(data);

            case EXPLORER -> processExplorerUnlocks(data);

            case TRADER -> processTraderUnlocks(data);
        }
    }

    private static void processWarriorUnlocks(
            PlayerJournalData data
    ) {

        int advancements =
                data.getProgress().getAdvancementCount();

        if (advancements >= 1) {

            System.out.println(
                    "DIMENSION ENGINE -> Warrior Monument I Unlocked"
            );

            StructureGenerationPipeline.process(
                    StructureRegistry.WARRIOR_MONUMENT_I
            );
        }
    }

    private static void processMinerUnlocks(
            PlayerJournalData data
    ) {

        int advancements =
                data.getProgress().getAdvancementCount();

        if (advancements >= 1) {

            System.out.println(
                    "DIMENSION ENGINE -> Miner Monument I Unlocked"
            );

            StructureGenerationPipeline.process(
                    StructureRegistry.MINER_MONUMENT_I
            );
        }
    }

    private static void processFarmerUnlocks(
            PlayerJournalData data
    ) {

        int advancements =
                data.getProgress().getAdvancementCount();

        if (advancements >= 1) {

            System.out.println(
                    "DIMENSION ENGINE -> Farmer Monument I Unlocked"
            );

            StructureGenerationPipeline.process(
                    StructureRegistry.FARMER_MONUMENT_I
            );
        }
    }

    private static void processExplorerUnlocks(
            PlayerJournalData data
    ) {

        int advancements =
                data.getProgress().getAdvancementCount();

        if (advancements >= 1) {

            System.out.println(
                    "DIMENSION ENGINE -> Explorer Monument I Unlocked"
            );

            StructureGenerationPipeline.process(
                    StructureRegistry.EXPLORER_MONUMENT_I
            );
        }
    }

    private static void processTraderUnlocks(
            PlayerJournalData data
    ) {

        int advancements =
                data.getProgress().getAdvancementCount();

        if (advancements >= 1) {

            System.out.println(
                    "DIMENSION ENGINE -> Trader Monument I Unlocked"
            );

            StructureGenerationPipeline.process(
                    StructureRegistry.TRADER_MONUMENT_I
            );
        }
    }
}