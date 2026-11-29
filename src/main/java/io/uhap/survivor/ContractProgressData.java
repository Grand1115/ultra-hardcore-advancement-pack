package io.uhap.survivor;

public class ContractProgressData {

    private int wheatHarvested;
    private int potatoesHarvested;
    private int carrotsHarvested;
    private int pumpkinsHarvested;
    private int melonsHarvested;

    private int coalMined;
    private int ironMined;
    private int copperMined;
    private int goldMined;
    private int redstoneMined;
    private int lapisMined;
    private int diamondMined;
    private int emeraldMined;
    private int ancientDebrisMined;

    private int villagerTrades;
    private int animalsBred;

    private int zombieKills;
    private int skeletonKills;
    private int spiderKills;
    private int creeperKills;
    private int pillagerKills;
    private int hostileMobKills;

    private boolean dragonKilled;
    private boolean witherKilled;
    private boolean wardenKilled;

    private boolean netherVisited;
    private boolean endVisited;

    private int raidsWon;

    private boolean villageDiscovered;
    private boolean shipwreckDiscovered;
    private boolean desertTempleDiscovered;
    private boolean jungleTempleDiscovered;
    private boolean strongholdDiscovered;
    private boolean oceanMonumentDiscovered;
    private boolean ancientCityDiscovered;

    private boolean blazeRodObtained;

    private boolean structureExplorerCompleted;
    private boolean masterExplorerCompleted;
    private boolean beaconBuilt;

    public int getWheatHarvested() {
        return wheatHarvested;
    }

    public void addWheatHarvested(int amount) {
        wheatHarvested += amount;
    }

    public int getPotatoesHarvested() {
        return potatoesHarvested;
    }

    public void addPotatoesHarvested(int amount) {
        potatoesHarvested += amount;
    }

    public int getCarrotsHarvested() {
        return carrotsHarvested;
    }

    public void addCarrotsHarvested(int amount) {
        carrotsHarvested += amount;
    }

    public int getPumpkinsHarvested() {
        return pumpkinsHarvested;
    }

    public void addPumpkinsHarvested(int amount) {
        pumpkinsHarvested += amount;
    }

    public int getMelonsHarvested() {
        return melonsHarvested;
    }

    public void addMelonsHarvested(int amount) {
        melonsHarvested += amount;
    }

    public int getCoalMined() {
        return coalMined;
    }

    public void addCoalMined(int amount) {
        coalMined += amount;
    }

    public int getIronMined() {
        return ironMined;
    }

    public void addIronMined(int amount) {
        ironMined += amount;
    }

    public int getCopperMined() {
        return copperMined;
    }

    public void addCopperMined(int amount) {
        copperMined += amount;
    }

    public int getGoldMined() {
        return goldMined;
    }

    public void addGoldMined(int amount) {
        goldMined += amount;
    }

    public int getRedstoneMined() {
        return redstoneMined;
    }

    public void addRedstoneMined(int amount) {
        redstoneMined += amount;
    }

    public int getLapisMined() {
        return lapisMined;
    }

    public void addLapisMined(int amount) {
        lapisMined += amount;
    }

    public int getDiamondMined() {
        return diamondMined;
    }

    public void addDiamondMined(int amount) {
        diamondMined += amount;
    }

    public int getEmeraldMined() {
        return emeraldMined;
    }

    public void addEmeraldMined(int amount) {
        emeraldMined += amount;
    }

    public int getAncientDebrisMined() {
        return ancientDebrisMined;
    }

    public void addAncientDebrisMined(int amount) {
        ancientDebrisMined += amount;
    }

    public int getVillagerTrades() {
        return villagerTrades;
    }

    public void addVillagerTrade() {
        villagerTrades++;
    }

    public int getAnimalsBred() {
        return animalsBred;
    }

    public void addAnimalBred() {
        animalsBred++;
    }

    public int getZombieKills() {
        return zombieKills;
    }

    public void addZombieKill() {
        zombieKills++;
        hostileMobKills++;
    }

    public int getSkeletonKills() {
        return skeletonKills;
    }

    public void addSkeletonKill() {
        skeletonKills++;
        hostileMobKills++;
    }

    public int getSpiderKills() {
        return spiderKills;
    }

    public void addSpiderKill() {
        spiderKills++;
        hostileMobKills++;
    }

    public int getCreeperKills() {
        return creeperKills;
    }

    public void addCreeperKill() {
        creeperKills++;
        hostileMobKills++;
    }

    public int getPillagerKills() {
        return pillagerKills;
    }

    public void addPillagerKill() {
        pillagerKills++;
        hostileMobKills++;
    }

    public int getHostileMobKills() {
        return hostileMobKills;
    }

    public boolean isDragonKilled() {
        return dragonKilled;
    }

    public void setDragonKilled() {
        dragonKilled = true;
    }

    public boolean isWitherKilled() {
        return witherKilled;
    }

    public void setWitherKilled() {
        witherKilled = true;
    }

    public boolean isWardenKilled() {
        return wardenKilled;
    }

    public void setWardenKilled() {
        wardenKilled = true;
    }

    public boolean isNetherVisited() {
        return netherVisited;
    }

    public void setNetherVisited() {
        netherVisited = true;
    }

    public boolean isEndVisited() {
        return endVisited;
    }

    public void setEndVisited() {
        endVisited = true;
    }

    public int getRaidsWon() {
        return raidsWon;
    }

    public void addRaidWin() {
        raidsWon++;
    }

    public boolean isVillageDiscovered() {
        return villageDiscovered;
    }

    public void setVillageDiscovered() {
        villageDiscovered = true;
    }

    public boolean isShipwreckDiscovered() {
        return shipwreckDiscovered;
    }

    public void setShipwreckDiscovered() {
        shipwreckDiscovered = true;
    }

    public boolean isDesertTempleDiscovered() {
        return desertTempleDiscovered;
    }

    public void setDesertTempleDiscovered() {
        desertTempleDiscovered = true;
    }

    public boolean isJungleTempleDiscovered() {
        return jungleTempleDiscovered;
    }

    public void setJungleTempleDiscovered() {
        jungleTempleDiscovered = true;
    }

    public boolean isStrongholdDiscovered() {
        return strongholdDiscovered;
    }

    public void setStrongholdDiscovered() {
        strongholdDiscovered = true;
    }

    public boolean isOceanMonumentDiscovered() {
        return oceanMonumentDiscovered;
    }

    public void setOceanMonumentDiscovered() {
        oceanMonumentDiscovered = true;
    }

    public boolean isAncientCityDiscovered() {
        return ancientCityDiscovered;
    }

    public void setAncientCityDiscovered() {
        ancientCityDiscovered = true;
    }

    public boolean isBlazeRodObtained() {
        return blazeRodObtained;
    }

    public void setBlazeRodObtained() {
        blazeRodObtained = true;
    }

    public boolean isStructureExplorerCompleted() {
        return structureExplorerCompleted;
    }

    public void setStructureExplorerCompleted() {
        structureExplorerCompleted = true;
    }

    public boolean isMasterExplorerCompleted() {
        return masterExplorerCompleted;
    }

    public void setMasterExplorerCompleted() {
        masterExplorerCompleted = true;
    }

    public boolean isBeaconBuilt() {
        return beaconBuilt;
    }

    public void setBeaconBuilt() {
        beaconBuilt = true;
    }
}