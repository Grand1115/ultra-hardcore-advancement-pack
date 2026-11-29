package io.uhap.item;

import net.minecraft.world.item.Item;

public class ModItems
{
    public static final Item SURVIVOR_JOURNAL =
            UHAPItemRegistry.registerItem(
                    "survivor_journal",
                    SurvivorJournalItem::new
            );

    public static final Item VILLAGE_CONTRACT =
            UHAPItemRegistry.registerItem(
                    "village_contract",
                    VillageContractItem::new
            );

    public static final Item COMMON_CONTRACT_SEAL =
            UHAPItemRegistry.registerItem(
                    "common_contract_seal",
                    CommonContractSealItem::new
            );

    public static final Item RARE_CONTRACT_SEAL =
            UHAPItemRegistry.registerItem(
                    "rare_contract_seal",
                    RareContractSealItem::new
            );

    public static final Item ELITE_CONTRACT_SEAL =
            UHAPItemRegistry.registerItem(
                    "elite_contract_seal",
                    EliteContractSealItem::new
            );

    public static final Item ULTIMATE_CONTRACT_SEAL =
            UHAPItemRegistry.registerItem(
                    "ultimate_contract_seal",
                    UltimateContractSealItem::new
            );

    public static void initialize()
    {
    }
}