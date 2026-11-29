package io.uhap.survivor;

public class TradeUnlockManager
{
    public static boolean isUnlocked(
            TradeRequirement requirement
    )
    {
        return requirement == TradeRequirement.NONE;
    }
}