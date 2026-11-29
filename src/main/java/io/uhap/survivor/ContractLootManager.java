package io.uhap.survivor;

import io.uhap.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;

public final class ContractLootManager {

    public static void initialize() {

        LootTableEvents.MODIFY.register(
                (key, tableBuilder, source, registries) -> {

                    String lootTable =
                            key.toString();

                    if (!lootTable.contains("chests")) {
                        return;
                    }

                    tableBuilder.withPool(
                            LootPool.lootPool()

                                    .add(
                                            LootItem.lootTableItem(
                                                    ModItems.VILLAGE_CONTRACT
                                            )
                                    )

                                    .add(
                                            LootItem.lootTableItem(
                                                    ModItems.COMMON_CONTRACT_SEAL
                                            )
                                    )

                                    .add(
                                            LootItem.lootTableItem(
                                                    ModItems.RARE_CONTRACT_SEAL
                                            )
                                    )

                                    .add(
                                            LootItem.lootTableItem(
                                                    ModItems.ELITE_CONTRACT_SEAL
                                            )
                                    )

                                    .add(
                                            LootItem.lootTableItem(
                                                    ModItems.ULTIMATE_CONTRACT_SEAL
                                            )
                                    )
                    );
                }
        );
    }

    private ContractLootManager() {
    }
}