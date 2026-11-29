package io.uhap.survivor;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.Structure;

public final class StructureTrackingEvents {

    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(
                server -> {

                    for (ServerPlayer player :
                            server.getPlayerList().getPlayers()) {

                        ContractProgressData data =
                                ContractProgressManager.getData(
                                        player.getUUID()
                                );

                        ServerLevel level =
                                (ServerLevel) player.level();

                        BlockPos pos =
                                player.blockPosition();

                        if (level.isVillage(pos)) {
                            data.setVillageDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.SHIPWRECK
                        )) {
                            data.setShipwreckDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.DESERT_PYRAMID
                        )) {
                            data.setDesertTempleDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.JUNGLE_TEMPLE
                        )) {
                            data.setJungleTempleDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.STRONGHOLD
                        )) {
                            data.setStrongholdDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.OCEAN_MONUMENT
                        )) {
                            data.setOceanMonumentDiscovered();
                        }

                        if (isInsideStructure(
                                level,
                                pos,
                                BuiltinStructures.ANCIENT_CITY
                        )) {
                            data.setAncientCityDiscovered();
                        }

                        if (data.isVillageDiscovered()
                                || data.isShipwreckDiscovered()
                                || data.isDesertTempleDiscovered()
                                || data.isJungleTempleDiscovered()
                                || data.isStrongholdDiscovered()
                                || data.isOceanMonumentDiscovered()
                                || data.isAncientCityDiscovered()) {

                            data.setStructureExplorerCompleted();
                        }

                        if (data.isVillageDiscovered()
                                && data.isShipwreckDiscovered()
                                && data.isDesertTempleDiscovered()
                                && data.isJungleTempleDiscovered()
                                && data.isStrongholdDiscovered()
                                && data.isOceanMonumentDiscovered()
                                && data.isAncientCityDiscovered()) {

                            data.setMasterExplorerCompleted();
                        }
                    }
                }
        );
    }

    private static boolean isInsideStructure(
            ServerLevel level,
            BlockPos pos,
            ResourceKey<Structure> structureKey
    ) {
        Structure structure =
                level.structureManager()
                        .registryAccess()
                        .lookupOrThrow(Registries.STRUCTURE)
                        .getValue(structureKey);

        if (structure == null) {
            return false;
        }

        return level.structureManager()
                .getStructureAt(pos, structure)
                .isValid();
    }

    private StructureTrackingEvents() {
    }
}