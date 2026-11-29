package io.uhap.survivor;

import net.minecraft.world.entity.player.Player;

public final class ContractRequirementManager {

    public static boolean canComplete(
            Player player,
            Contract contract
    ) {

        ContractProgressData data =
                ContractProgressManager.getData(
                        player.getUUID()
                );

        return switch (contract.name()) {

            // Farming

            case "Wheat Supplier" ->
                    data.getWheatHarvested() >= 64;

            case "Potato Supplier" ->
                    data.getPotatoesHarvested() >= 64;

            case "Potato Distributor" ->
                    data.getPotatoesHarvested() >= 128;

            case "Carrot Supplier" ->
                    data.getCarrotsHarvested() >= 64;

            case "Carrot Distributor" ->
                    data.getCarrotsHarvested() >= 128;

            case "Pumpkin Farmer" ->
                    data.getPumpkinsHarvested() >= 32;

            case "Pumpkin Distributor" ->
                    data.getPumpkinsHarvested() >= 64;

            case "Melon Farmer" ->
                    data.getMelonsHarvested() >= 32;

            case "Melon Distributor" ->
                    data.getMelonsHarvested() >= 64;

            case "Master Farmer" ->
                    data.getWheatHarvested()
                            + data.getPotatoesHarvested()
                            + data.getCarrotsHarvested()
                            + data.getPumpkinsHarvested()
                            + data.getMelonsHarvested()
                            >= 1000;

            case "Agricultural Empire" ->
                    data.getWheatHarvested()
                            + data.getPotatoesHarvested()
                            + data.getCarrotsHarvested()
                            + data.getPumpkinsHarvested()
                            + data.getMelonsHarvested()
                            >= 5000;

            case "Agricultural Legend" ->
                    data.getWheatHarvested()
                            + data.getPotatoesHarvested()
                            + data.getCarrotsHarvested()
                            + data.getPumpkinsHarvested()
                            + data.getMelonsHarvested()
                            >= 10000;

            // Mining

            case "Coal Prospector" ->
                    data.getCoalMined() >= 32;

            case "Iron Prospector" ->
                    data.getIronMined() >= 32;

            case "Copper Prospector" ->
                    data.getCopperMined() >= 64;

            case "Gold Rush" ->
                    data.getGoldMined() >= 32;

            case "Redstone Prospector" ->
                    data.getRedstoneMined() >= 128;

            case "Redstone Engineer" ->
                    data.getRedstoneMined() >= 128;

            case "Lapis Collector" ->
                    data.getLapisMined() >= 64;

            case "Diamond Hunter" ->
                    data.getDiamondMined() >= 16;

            case "Diamond Magnate" ->
                    data.getDiamondMined() >= 64;

            case "Master Prospector" ->
                    data.getDiamondMined() >= 256;

            case "Emerald Prospector" ->
                    data.getEmeraldMined() >= 16;

            case "Emerald Baron" ->
                    data.getEmeraldMined() >= 32;

            case "Ancient Debris Hunter" ->
                    data.getAncientDebrisMined() >= 16;

            case "Netherite Baron" ->
                    data.getAncientDebrisMined() >= 1000;

            // Trading

            case "Merchant" ->
                    data.getVillagerTrades() >= 10;

            case "Village Business" ->
                    data.getVillagerTrades() >= 50;

            case "Professional Merchant" ->
                    data.getVillagerTrades() >= 100;

            case "Master Merchant" ->
                    data.getVillagerTrades() >= 250;

            case "Trade Empire" ->
                    data.getVillagerTrades() >= 3000;

            // Animals

            case "Animal Breeder" ->
                    data.getAnimalsBred() >= 10;

            case "Livestock Expansion" ->
                    data.getAnimalsBred() >= 25;

            case "Master Breeder" ->
                    data.getAnimalsBred() >= 50;

            // Combat

            case "Zombie Slayer" ->
                    data.getZombieKills() >= 25;

            case "Skeleton Hunter" ->
                    data.getSkeletonKills() >= 25;

            case "Spider Exterminator" ->
                    data.getSpiderKills() >= 25;

            case "Creeper Hunter" ->
                    data.getCreeperKills() >= 10;

            case "Creeper Exterminator" ->
                    data.getCreeperKills() >= 50;

            case "Monster Hunter" ->
                    data.getHostileMobKills() >= 100;

            case "Monster Exterminator" ->
                    data.getHostileMobKills() >= 1000;

            case "Pillager Hunter" ->
                    data.getPillagerKills() >= 50;

            // Bosses

            case "Dragon Slayer" ->
                    data.isDragonKilled();

            case "Wither Slayer" ->
                    data.isWitherKilled();

            case "Warden Slayer" ->
                    data.isWardenKilled();

            // Nether

            case "Nether Explorer" ->
                    data.isNetherVisited();

            case "Blaze Hunter" ->
                    data.isBlazeRodObtained();

            // Dimensions

            case "Dimension Traveller" ->
                    data.isNetherVisited()
                            && data.isEndVisited();

            case "World Traveller" ->
                    data.isNetherVisited()
                            && data.isEndVisited();

            // Raids

            case "Raid Defender" ->
                    data.getRaidsWon() >= 1;

            case "Raid Champion" ->
                    data.getRaidsWon() >= 10;

            // Structures

            case "Village Explorer" ->
                    data.isVillageDiscovered();

            case "Shipwreck Explorer" ->
                    data.isShipwreckDiscovered();

            case "Desert Explorer" ->
                    data.isDesertTempleDiscovered();

            case "Jungle Explorer" ->
                    data.isJungleTempleDiscovered();

            case "Stronghold Explorer" ->
                    data.isStrongholdDiscovered();

            case "Ocean Explorer" ->
                    data.isOceanMonumentDiscovered();

            case "Ancient Knowledge" ->
                    data.isAncientCityDiscovered();

            case "Structure Explorer" ->
                    data.isStructureExplorerCompleted();

            case "Master Explorer" ->
                    data.isMasterExplorerCompleted();

            default -> false;
        };
    }

    private ContractRequirementManager() {
    }
}