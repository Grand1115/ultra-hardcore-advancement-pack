package io.uhap.journal;

import java.util.HashSet;
import java.util.Set;

public class AdvancementProgress
{
    private int advancementCount;

    private final Set<String> completedAdvancements =
            new HashSet<>();

    public int getAdvancementCount()
    {
        return advancementCount;
    }

    public void setAdvancementCount(
            int advancementCount
    )
    {
        this.advancementCount =
                advancementCount;
    }

    public int getProgressPercentage(
            int totalAdvancements
    )
    {
        if (totalAdvancements <= 0)
        {
            return 0;
        }

        return (advancementCount * 100)
                / totalAdvancements;
    }

    public void addCompletedAdvancement(
            String advancement
    )
    {
        completedAdvancements.add(
                advancement
        );
    }

    public boolean hasCompletedAdvancement(
            String advancement
    )
    {
        return completedAdvancements.contains(
                advancement
        );
    }

    public Set<String> getCompletedAdvancements()
    {
        return completedAdvancements;
    }
}