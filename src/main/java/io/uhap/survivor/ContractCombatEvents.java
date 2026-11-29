package io.uhap.survivor;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.zombie.Zombie;

public final class ContractCombatEvents {

    public static void initialize() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, damageSource) -> {

                    if (!(damageSource.getEntity()
                            instanceof ServerPlayer player)) {
                        return;
                    }

                    ContractProgressData data =
                            ContractProgressManager.getData(
                                    player.getUUID()
                            );

                    if (entity instanceof Zombie) {
                        data.addZombieKill();
                    }

                    if (entity instanceof Skeleton) {
                        data.addSkeletonKill();
                    }

                    if (entity instanceof Spider) {
                        data.addSpiderKill();
                    }

                    if (entity instanceof Creeper) {
                        data.addCreeperKill();
                    }

                    if (entity instanceof Pillager) {
                        data.addPillagerKill();
                    }

                    if (entity instanceof EnderDragon) {
                        data.setDragonKilled();
                    }

                    if (entity instanceof WitherBoss) {
                        data.setWitherKilled();
                    }

                    if (entity instanceof Warden) {
                        data.setWardenKilled();
                    }
                    ContractCheckManager.check(player);
                }
        );
    }

    private ContractCombatEvents() {
    }
}