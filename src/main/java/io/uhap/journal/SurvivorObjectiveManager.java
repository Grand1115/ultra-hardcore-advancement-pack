package io.uhap.journal;

import io.uhap.survivor.SurvivorPath;

import java.util.List;

public class SurvivorObjectiveManager {

    public static String getCurrentObjective(
            PlayerJournalData data
    ) {

        if (!data.hasChosenPath()) {
            return "Choose a Path";
        }

        List<String> advancements =
                PathAdvancementManager.getAdvancements(
                        data.getSelectedPath()
                );

        for (String advancement : advancements) {

            if (!data.getProgress()
                    .hasCompletedAdvancement(
                            advancement
                    )) {

                return formatAdvancementName(
                        advancement
                                .replace(
                                        "uhap:",
                                        ""
                                )
                );
            }
        }

        return "Path Complete";
    }

    private static String formatAdvancementName(
            String advancement
    ) {

        String[] words =
                advancement.split("_");

        StringBuilder builder =
                new StringBuilder();

        for (String word : words) {

            builder.append(
                    Character.toUpperCase(
                            word.charAt(0)
                    )
            ).append(
                    word.substring(1)
            ).append(" ");
        }

        return builder.toString().trim();
    }
}
