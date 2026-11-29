package io.uhap.survivor;

import java.util.ArrayList;
import java.util.List;

public final class ContractRegistry {

    private static final List<Contract> CONTRACTS =
            new ArrayList<>();

    static {

        // NOVICE

        CONTRACTS.add(
                new Contract(
                        "Iron Prospector",
                        "Mine 32 Iron Ore",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Skeleton Hunter",
                        "Kill 25 Skeletons",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Zombie Slayer",
                        "Kill 25 Zombies",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Spider Exterminator",
                        "Kill 25 Spiders",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Creeper Hunter",
                        "Kill 10 Creepers",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Copper Prospector",
                        "Mine 64 Copper Ore",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Potato Supplier",
                        "Harvest 64 Potatoes",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Carrot Supplier",
                        "Harvest 64 Carrots",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Pumpkin Farmer",
                        "Harvest 32 Pumpkins",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Melon Farmer",
                        "Harvest 32 Melons",
                        ContractTier.NOVICE,
                        10
                )
        );

        // APPRENTICE

        CONTRACTS.add(
                new Contract(
                        "Potato Distributor",
                        "Harvest 128 Potatoes",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Carrot Distributor",
                        "Harvest 128 Carrots",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Pumpkin Distributor",
                        "Harvest 64 Pumpkins",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Melon Distributor",
                        "Harvest 64 Melons",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Gold Rush",
                        "Mine 32 Gold Ore",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Redstone Prospector",
                        "Mine 128 Redstone Ore",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Lapis Collector",
                        "Mine 64 Lapis Ore",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Creeper Exterminator",
                        "Kill 50 Creepers",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Village Business",
                        "Complete 50 Villager Trades",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Livestock Expansion",
                        "Breed 25 Animals",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Master Breeder",
                        "Breed 50 Animals",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Village Explorer",
                        "Discover 3 Villages",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Shipwreck Explorer",
                        "Discover a Shipwreck",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Desert Explorer",
                        "Discover a Desert Temple",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        // EXPERT

        CONTRACTS.add(
                new Contract(
                        "Diamond Hunter",
                        "Mine 16 Diamonds",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Emerald Prospector",
                        "Mine 16 Emerald Ore",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Redstone Engineer",
                        "Mine 128 Redstone Ore",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Monster Hunter",
                        "Kill 100 Hostile Mobs",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Raid Defender",
                        "Win a Raid",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Pillager Hunter",
                        "Kill 50 Pillagers",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Jungle Explorer",
                        "Discover a Jungle Temple",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Treasure Hunter",
                        "Locate Buried Treasure",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Master Farmer",
                        "Harvest 1000 Crops",
                        ContractTier.EXPERT,
                        50
                )
        );

        // MASTER

        CONTRACTS.add(
                new Contract(
                        "Diamond Magnate",
                        "Mine 64 Diamonds",
                        ContractTier.MASTER,
                        100
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Emerald Baron",
                        "Mine 32 Emerald Ore",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Ancient Debris Hunter",
                        "Mine 16 Ancient Debris",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Agricultural Empire",
                        "Harvest 5000 Crops",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Professional Merchant",
                        "Complete 100 Villager Trades",
                        ContractTier.MASTER,
                        100
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Master Merchant",
                        "Complete 250 Villager Trades",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Raid Champion",
                        "Win 10 Raids",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Monster Exterminator",
                        "Kill 1000 Hostile Mobs",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Ancient Knowledge",
                        "Discover an Ancient City",
                        ContractTier.MASTER,
                        175
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Dimension Traveller",
                        "Visit Overworld, Nether and End",
                        ContractTier.MASTER,
                        150
                )
        );

        // LEGENDARY

        CONTRACTS.add(
                new Contract(
                        "Dragon Slayer",
                        "Defeat the Ender Dragon",
                        ContractTier.LEGENDARY,
                        250
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Warden Slayer",
                        "Defeat the Warden",
                        ContractTier.LEGENDARY,
                        1000
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Master Explorer",
                        "Discover Every Major Structure",
                        ContractTier.LEGENDARY,
                        1000
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Trade Empire",
                        "Complete 3000 Villager Trades",
                        ContractTier.LEGENDARY,
                        1000
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Agricultural Legend",
                        "Harvest 10000 Crops",
                        ContractTier.LEGENDARY,
                        1000
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Master Prospector",
                        "Mine 256 Diamonds",
                        ContractTier.LEGENDARY,
                        1000
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Netherite Baron",
                        "Mine 1000 Ancient Debris",
                        ContractTier.LEGENDARY,
                        1500
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Nether Explorer",
                        "Enter the Nether",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Blaze Hunter",
                        "Obtain a Blaze Rod",
                        ContractTier.EXPERT,
                        50
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Stronghold Explorer",
                        "Locate a Stronghold",
                        ContractTier.MASTER,
                        100
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Ocean Explorer",
                        "Discover an Ocean Monument",
                        ContractTier.MASTER,
                        125
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Wither Slayer",
                        "Defeat the Wither",
                        ContractTier.LEGENDARY,
                        250
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Coal Prospector",
                        "Mine 32 Coal Ore",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Wheat Supplier",
                        "Harvest 64 Wheat",
                        ContractTier.NOVICE,
                        10
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Animal Breeder",
                        "Breed 10 Animals",
                        ContractTier.APPRENTICE,
                        25
                )

        );

        CONTRACTS.add(
                new Contract(
                        "Structure Explorer",
                        "Discover Any Major Structure",
                        ContractTier.APPRENTICE,
                        25
                )
        );

        CONTRACTS.add(
                new Contract(
                        "World Traveller",
                        "Visit the Nether and End",
                        ContractTier.LEGENDARY,
                        250
                )
        );

        CONTRACTS.add(
                new Contract(
                        "Merchant",
                        "Complete 10 Villager Trades",
                        ContractTier.NOVICE,
                        10
                )
        );
    }

    public static List<Contract> getContracts() {
        return CONTRACTS;
    }

    private ContractRegistry() {
    }
}