package io.uhap.journal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public final class AdvancementChainBuilder {

    public static void main(String[] args) throws IOException {

        Path advancementFolder =
                Path.of(
                        "src/main/resources/data/uhap/advancement"
                );

        Map<String, List<String>> childMap =
                new HashMap<>();

        Files.walk(advancementFolder)
                .filter(path ->
                        path.toString().endsWith(".json"))
                .forEach(path -> {

                    try {

                        String fileName =
                                path.getFileName()
                                        .toString()
                                        .replace(".json", "");

                        String content =
                                Files.readString(path);

                        String marker =
                                "\"parent\": \"uhap:";

                        int start =
                                content.indexOf(marker);

                        if (start == -1) {
                            return;
                        }

                        start += marker.length();

                        int end =
                                content.indexOf(
                                        "\"",
                                        start
                                );

                        String parent =
                                content.substring(
                                        start,
                                        end
                                );

                        childMap
                                .computeIfAbsent(
                                        parent,
                                        key -> new ArrayList<>()
                                )
                                .add(
                                        fileName
                                );

                    } catch (Exception exception) {
                        exception.printStackTrace();
                    }
                });

        System.out.println();
        System.out.println(
                "===== TRADER ADVANCEMENTS ====="
        );

        printBreadthFirst(
                childMap,
                "village_visitor"
        );
    }

    private static void printBreadthFirst(
            Map<String, List<String>> childMap,
            String root
    ) {

        Set<String> visited =
                new HashSet<>();

        Queue<String> queue =
                new LinkedList<>();

        queue.add(root);
        visited.add(root);

        while (!queue.isEmpty()) {

            String current =
                    queue.poll();

            if (!current.equals(root)) {

                System.out.println(
                        "\"uhap:"
                                + current
                                + "\","
                );
            }

            List<String> children =
                    childMap.get(current);

            if (children == null) {
                continue;
            }

            Collections.sort(children);

            for (String child : children) {

                if (visited.add(child)) {
                    queue.add(child);
                }
            }
        }
    }

    private AdvancementChainBuilder() {
    }
}