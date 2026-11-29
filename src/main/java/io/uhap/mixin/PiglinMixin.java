package io.uhap.mixin;

import net.minecraft.world.entity.monster.piglin.Piglin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Piglin.class)
public class PiglinMixin {

    @Inject(
            method = "tick",
            at = @At("HEAD")
    )
    private void uhap$preventZombification(
            CallbackInfo ci
    ) {
        Piglin piglin =
                (Piglin) (Object) this;

        piglin.setImmuneToZombification(
                true
        );
    }
}