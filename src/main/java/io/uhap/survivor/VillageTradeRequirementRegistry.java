package io.uhap.survivor;

public final class VillageTradeRequirementRegistry
{
    public static String getRequirement(String profession)
    {
        if (profession.contains("cleric"))
        {
            return "The Survivor Awakens";
        }

        if (profession.contains("farmer"))
        {
            return "Local Supplier";
        }

        if (profession.contains("librarian"))
        {
            return "Village Scholar";
        }

        if (profession.contains("cartographer"))
        {
            return "Wayfarer";
        }

        if (profession.contains("toolsmith"))
        {
            return "Miner Master";
        }

        if (profession.contains("weaponsmith"))
        {
            return "Warrior Master";
        }

        return "None";
    }

    private VillageTradeRequirementRegistry()
    {
    }
}