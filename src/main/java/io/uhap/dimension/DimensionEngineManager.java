package io.uhap.dimension;

import io.uhap.journal.PlayerJournalData;
import io.uhap.journal.SurvivorPath;

public class DimensionEngineManager {

    public static void processProgression(
            PlayerJournalData data
    ) {

        if (!data.hasChosenPath()) {
            return;
        }

        SurvivorPath path =
                data.getSelectedPath();

        switch (path) {

            case WARRIOR ->
                    processWarrior(data);

            case MINER ->
                    processMiner(data);

            case FARMER ->
                    processFarmer(data);

            case EXPLORER ->
                    processExplorer(data);

            case TRADER ->
                    processTrader(data);
        }
    }

    private static void processWarrior(
            PlayerJournalData data
    ) {

    }

    private static void processMiner(
            PlayerJournalData data
    ) {

    }

    private static void processFarmer(
            PlayerJournalData data
    ) {

    }

    private static void processExplorer(
            PlayerJournalData data
    ) {

    }

    private static void processTrader(
            PlayerJournalData data
    ) {

    }
}