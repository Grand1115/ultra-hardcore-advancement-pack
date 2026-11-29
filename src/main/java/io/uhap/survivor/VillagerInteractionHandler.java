package io.uhap.survivor;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.world.InteractionResult;

public final class VillagerInteractionHandler {

    public static void initialize() {

        UseEntityCallback.EVENT.register(
                (player, world, hand, entity, hitResult) -> {

                    ContractProgressManager
                            .getData(player.getUUID())
                            .addVillagerTrade();

                    System.out.println(
                            "UHAP CONTRACT -> Villager Trade"
                    );

                    return InteractionResult.PASS;
                }
        );
    }

    private VillagerInteractionHandler() {
    }
}