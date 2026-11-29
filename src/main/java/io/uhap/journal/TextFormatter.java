package io.uhap.journal;

public class TextFormatter {

    public static String formatEnum(Enum<?> value) {

        String text =
                value.name()
                        .toLowerCase()
                        .replace("_", " ");

        String[] words = text.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {

            result.append(
                    Character.toUpperCase(word.charAt(0))
            );

            result.append(
                    word.substring(1)
            );

            result.append(" ");
        }

        return result.toString().trim();
    }
}