package io.uhap.survivor;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Blocks;

public final class ContractProgressEvents {

    public static void initialize() {

        PlayerBlockBreakEvents.AFTER.register(
                (world, player, pos, state, blockEntity) -> {

                    ContractProgressData data =
                            ContractProgressManager.getData(
                                    player.getUUID()
                            );

                    // Mining

                    if (state.is(Blocks.COAL_ORE)
                            || state.is(Blocks.DEEPSLATE_COAL_ORE)) {

                        data.addCoalMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.IRON_ORE)
                            || state.is(Blocks.DEEPSLATE_IRON_ORE)) {

                        data.addIronMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.COPPER_ORE)
                            || state.is(Blocks.DEEPSLATE_COPPER_ORE)) {

                        data.addCopperMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.GOLD_ORE)
                            || state.is(Blocks.DEEPSLATE_GOLD_ORE)
                            || state.is(Blocks.NETHER_GOLD_ORE)) {

                        data.addGoldMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.REDSTONE_ORE)
                            || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)) {

                        data.addRedstoneMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.LAPIS_ORE)
                            || state.is(Blocks.DEEPSLATE_LAPIS_ORE)) {

                        data.addLapisMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.DIAMOND_ORE)
                            || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)) {

                        data.addDiamondMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.EMERALD_ORE)
                            || state.is(Blocks.DEEPSLATE_EMERALD_ORE)) {

                        data.addEmeraldMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.ANCIENT_DEBRIS)) {

                        data.addAncientDebrisMined(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    // Farming

                    if (state.is(Blocks.WHEAT)) {

                        data.addWheatHarvested(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.POTATOES)) {

                        data.addPotatoesHarvested(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.CARROTS)) {

                        data.addCarrotsHarvested(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.PUMPKIN)) {

                        data.addPumpkinsHarvested(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }

                    if (state.is(Blocks.MELON)) {

                        data.addMelonsHarvested(1);
                        ContractCheckManager.check((ServerPlayer) player);
                    }
                }
        );
    }

    private ContractProgressEvents() {
    }
}