package io.uhap.survivor;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Animal;

public final class BreedingEventHandler {

    public static void initialize() {

        UseEntityCallback.EVENT.register(
                (player, world, hand, entity, hitResult) -> {

                    if (entity instanceof Animal) {

                        ContractProgressManager
                                .getData(player.getUUID())
                                .addAnimalBred();

                        System.out.println(
                                "UHAP CONTRACT -> Animal Interaction"
                        );
                    }

                    return InteractionResult.PASS;
                }
        );
    }

    private BreedingEventHandler() {
    }
}