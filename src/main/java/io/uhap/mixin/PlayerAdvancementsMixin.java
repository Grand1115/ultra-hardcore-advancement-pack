package io.uhap.mixin;

import io.uhap.journal.AdvancementTracker;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerAdvancements.class)
public class PlayerAdvancementsMixin {

    @Shadow
    @Final
    private ServerPlayer player;

    @Inject(
            method = "award",
            at = @At("TAIL")
    )
    private void uhap$onAdvancementAwarded(
            AdvancementHolder holder,
            String criterion,
            CallbackInfoReturnable<Boolean> cir
    ) {

        if (cir.getReturnValue()) {

            AdvancementTracker.onAdvancementCompleted(
                    player,
                    holder.id().toString()
            );
        }
    }
}