package io.uhap.survivor;

public final class AdvancementRequirementManager {

    public static String getRequirement(
            Contract contract
    ) {

        return switch (contract.name()) {

            case "Village Visitor" ->
                    "uhap:village_visitor";

            case "Village Scholar" ->
                    "uhap:village_scholar";

            case "Local Supplier" ->
                    "uhap:local_supplier";

            case "Village Discovery" ->
                    "uhap:village_visitor";

            case "Trial Chamber Expedition" ->
                    "uhap:trial_chamber_explorer";

            case "Master Enchanter" ->
                    "uhap:master_enchanter";

            case "Village Tycoon" ->
                    "uhap:village_tycoon";

            case "Village Supplier" ->
                    "uhap:village_supplier";

            case "Agricultural Empire" ->
                    "uhap:agricultural_empire";

            case "Ancient Knowledge" ->
                    "uhap:ancient_knowledge";

            case "Nether Pioneer" ->
                    "uhap:nether_pioneer";

            case "Dragon Slayer" ->
                    "uhap:dragon_slayer";

            case "Beacon Builder" ->
                    "uhap:beacon_builder";

            case "Ultimate Survivor" ->
                    "uhap:ultimate_survivor";

            case "Wheat Supplier" ->
                    "uhap:wheat_supplier";

            case "Animal Breeder" ->
                    "minecraft:husbandry/breed_an_animal";

            case "Merchant" ->
                    "minecraft:adventure/trade";

            case "World Traveller" ->
                    "uhap:world_traveller";

            case "Wither Slayer" ->
                    "uhap:wither_slayer";

            case "Warden Slayer" ->
                    "uhap:warden_slayer";

            case "The Apocalypse" ->
                    "uhap:the_apocalypse";

            default ->
                    null;
        };
    }

    private AdvancementRequirementManager() {
    }
}