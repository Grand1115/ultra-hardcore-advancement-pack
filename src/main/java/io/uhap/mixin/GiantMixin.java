package io.uhap.mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.entity.ai.goal.GoalSelector;

@Mixin(Mob.class)
public abstract class GiantMixin {

    @Shadow
    @Final
    protected GoalSelector goalSelector;

    @Shadow
    @Final
    protected GoalSelector targetSelector;

    @Inject(
            method = "registerGoals",
            at = @At("TAIL")
    )
    private void uhap$registerGiantGoals(
            CallbackInfo ci
    ) {

        if (!(((Object) this) instanceof Giant giant)) {
            return;
        }

        goalSelector.addGoal(
                3,
                new MeleeAttackGoal(
                        giant,
                        1.0,
                        true
                )
        );

        goalSelector.addGoal(
                7,
                new WaterAvoidingRandomStrollGoal(
                        giant,
                        1.0
                )
        );

        goalSelector.addGoal(
                8,
                new LookAtPlayerGoal(
                        giant,
                        Player.class,
                        16.0F
                )
        );

        goalSelector.addGoal(
                8,
                new RandomLookAroundGoal(
                        giant
                )
        );

        targetSelector.addGoal(
                1,
                new HurtByTargetGoal(
                        giant
                )
        );

        targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        giant,
                        Player.class,
                        true
                )
        );
    }
}