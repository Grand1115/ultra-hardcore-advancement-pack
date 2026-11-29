package io.uhap.journal;

import io.uhap.journal.SurvivorPath;

import java.util.List;

public final class PathAdvancementManager {

    public static List<String> getAdvancements(
            SurvivorPath path
    ) {
        return switch (path) {

            case WARRIOR -> List.of(
                    "uhap:first_blood",
                    "uhap:monster_hunter",
                    "uhap:creeper_crusher",
                    "uhap:hunter_of_monsters",
                    "uhap:mob_exterminator",
                    "uhap:skeleton_slayer",
                    "uhap:spider_hunter",
                    "uhap:undead_slayer",
                    "uhap:champion_challenge_2",
                    "uhap:monster_menagerie",
                    "uhap:raid_captain",
                    "uhap:raid_defender",
                    "uhap:master_marksman",
                    "uhap:dragon_slayer",
                    "uhap:nether_hunter",
                    "uhap:wither_hunter",
                    "uhap:champion_challenge_3",
                    "uhap:hero_of_the_village",
                    "uhap:against_all_odds",
                    "uhap:conqueror_of_the_end",
                    "uhap:conqueror_of_the_void",
                    "uhap:final_battle",
                    "uhap:master_slayer",
                    "uhap:unbreakable_warrior",
                    "uhap:keepers_of_the_flame",
                    "uhap:bane_of_the_undead",
                    "uhap:battle_hardened",
                    "uhap:champion_rank",
                    "uhap:hunter_of_the_end",
                    "uhap:master_warrior",
                    "uhap:warlord",
                    "uhap:master_of_the_nether",
                    "uhap:elite_hunter",
                    "uhap:weapon_master",
                    "uhap:arena_champion",
                    "uhap:legend_rank",
                    "uhap:apex_predator",
                    "uhap:champion_of_the_realm",
                    "uhap:executioner",
                    "uhap:master_of_war",
                    "uhap:nether_warlord",
                    "uhap:piglin_brute_exterminator",
                    "uhap:fully_armed",
                    "uhap:guardian_slayer",
                    "uhap:unbreakable",
                    "uhap:overwhelming_force",
                    "uhap:slayer_of_legends",
                    "uhap:nether_conqueror",
                    "uhap:bane_of_the_bastion",
                    "uhap:war_machine",
                    "uhap:berserker",
                    "uhap:elder_guardian",
                    "uhap:immortal_guardian",
                    "uhap:war_drummer",
                    "uhap:wither_slayer",
                    "uhap:doomslayer",
                    "uhap:beacon_of_hope",
                    "uhap:battlefield_legend"
            );

            case MINER -> List.of(
                    "uhap:coal_seeker",
                    "uhap:copper_collector",
                    "uhap:first_vein",
                    "uhap:cave_explorer",
                    "uhap:gold_rush",
                    "uhap:ore_hoarder",
                    "uhap:redstone_engineer",
                    "uhap:deep_delver",
                    "uhap:lapis_lazuli",
                    "uhap:cavern_cartographer",
                    "uhap:deep_slate_delver",
                    "uhap:fossil_hunter",
                    "uhap:diamond_discovery",
                    "uhap:gem_collector",
                    "uhap:diamond_empire",
                    "uhap:emerald_hunter",
                    "uhap:crystal_caverns",
                    "uhap:ancient_prospector",
                    "uhap:emerald_empire",
                    "uhap:fortune_favours",
                    "uhap:ancient_wealth",
                    "uhap:master_excavator",
                    "uhap:master_miner",
                    "uhap:master_geologist",
                    "uhap:veteran_of_the_depths"
            );

            case FARMER -> List.of(
                    "uhap:berry_picker",
                    "uhap:bread_winner",
                    "uhap:green_thumb",
                    "uhap:animal_breeder",
                    "uhap:root_crop_farmer",
                    "uhap:harvest_master",
                    "uhap:livestock_keeper",
                    "uhap:golden_harvest",
                    "uhap:pumpkin_patch",
                    "uhap:busy_bee",
                    "uhap:melon_farmer",
                    "uhap:master_beekeeper",
                    "uhap:rooted_in_farming",
                    "uhap:sweet_tooth"
            );

            case EXPLORER -> List.of(
                    "uhap:cartographer",
                    "uhap:far_from_home",
                    "uhap:skybound",
                    "uhap:traveller_1",
                    "uhap:treasure_seeker",
                    "uhap:traveller_2",
                    "uhap:lost_and_found",
                    "uhap:shipwreck_hunter",
                    "uhap:traveller_3",
                    "uhap:traveller_4",
                    "uhap:wayfarer",
                    "uhap:traveller_5",
                    "uhap:biome_hunter",
                    "uhap:traveller_6",
                    "uhap:adventurous_spirit",
                    "uhap:traveller_7",
                    "uhap:distant_lands",
                    "uhap:traveller_8",
                    "uhap:grand_expedition",
                    "uhap:traveller_9",
                    "uhap:master_traveller",
                    "uhap:trailblazer",
                    "uhap:endless_horizon",
                    "uhap:legendary_explorer",
                    "uhap:lord_of_the_skies"
            );

            case TRADER -> List.of(
                    "uhap:local_supplier",
                    "uhap:market_day",
                    "uhap:protection_first",
                    "uhap:village_protector",
                    "uhap:village_scholar",
                    "uhap:market_trader",
                    "uhap:new_tools",
                    "uhap:community_leader",
                    "uhap:cartographers_journey",
                    "uhap:keeper_of_the_archive",
                    "uhap:village_network",
                    "uhap:village_tycoon",
                    "uhap:wayfinder",
                    "uhap:community_helper",
                    "uhap:trusted_trader",
                    "uhap:agricultural_empire",
                    "uhap:master_merchant",
                    "uhap:prosperous_village",
                    "uhap:wandering_merchant",
                    "uhap:village_guardian",
                    "uhap:master_trader",
                    "uhap:village_builder",
                    "uhap:village_supplier",
                    "uhap:pillager_bane",
                    "uhap:village_legend",
                    "uhap:deep_roots",
                    "uhap:prosperous_community",
                    "uhap:settlement_master",
                    "uhap:economic_powerhouse",
                    "uhap:village_champion",
                    "uhap:survivor_capital"
            );
        };
    }

    private PathAdvancementManager() {
    }
}