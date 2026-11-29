package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class AutoTotemManager {

    private static long lastTotemUse;

    public static void initialize() {

        ServerLivingEntityEvents.ALLOW_DEATH.register(
                (entity, damageSource, damageAmount) -> {

                    if (!(entity instanceof ServerPlayer player)) {
                        return true;
                    }

                    if (!TrialAccessibilitySettings.isAutoTotemEnabled()) {
                        return true;
                    }

                    long currentTime =
                            System.currentTimeMillis();

                    if (currentTime - lastTotemUse
                            < TrialAccessibilitySettings
                            .getAutoTotemCooldownMillis()) {

                        return true;
                    }

                    lastTotemUse = currentTime;

                    player.setHealth(1.0F);

                    player.removeAllEffects();

                    player.addEffect(
                            new MobEffectInstance(
                                    MobEffects.REGENERATION,
                                    900,
                                    1
                            )
                    );

                    player.addEffect(
                            new MobEffectInstance(
                                    MobEffects.ABSORPTION,
                                    100,
                                    1
                            )
                    );

                    player.addEffect(
                            new MobEffectInstance(
                                    MobEffects.FIRE_RESISTANCE,
                                    800,
                                    0
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "🛡 Accessibility Auto Totem Activated!"
                            )
                    );

                    return false;
                }
        );
    }

    private AutoTotemManager() {
    }
}