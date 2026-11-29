package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.illager.Vindicator;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.spider.CaveSpider;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.zombie.Zombie;

public final class UltimateTrialCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(entity instanceof Zombie)
                            && !(entity instanceof Skeleton)
                            && !(entity instanceof Spider)
                            && !(entity instanceof CaveSpider)
                            && !(entity instanceof Pillager)
                            && !(entity instanceof Vindicator)
                            && !(entity instanceof Phantom)
                            && !(entity instanceof Blaze)
                            && !(entity instanceof Piglin)
                            && !(entity instanceof PiglinBrute)
                            && !(entity instanceof Witch)
                            && !(entity instanceof Enderman)
                            && !(entity instanceof Creeper)
                            && !(entity instanceof Ravager)) {
                        return;
                    }

                    UltimateTrialManager.onEnemyKilled();

                    if (!UltimateTrialManager.isTrialComplete()) {
                        return;
                    }

                    UltimateTrialManager.completeTrial();

                    ServerPlayer player =
                            UltimateTrialManager.getTrialPlayer();

                    if (player == null) {
                        return;
                    }

                    player.sendSystemMessage(
                            Component.literal(
                                    "================================"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "🏆 ULTIMATE TRIAL COMPLETE!"
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "Few have survived what you just endured."
                            )
                    );

                    player.sendSystemMessage(
                            Component.literal(
                                    "================================"
                            )
                    );
                }
        );
    }

    private UltimateTrialCombatEvents() {
    }
}