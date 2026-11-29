package io.uhap.survivor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
public final class TrialGiantAIManager {

    private static double lastX;
    private static double lastZ;

    private static int stuckTicks;

    public static void tick() {

        Giant giant = SurvivorTrialManager.getTrialGiant();

        if (giant == null) {
            return;
        }

        if (!giant.isAlive()) {
            return;
        }

        LivingEntity target = giant.getTarget();

        if (target == null) {
            stuckTicks = 0;
            return;
        }

        double movedDistance = Math.sqrt(
                Math.pow(giant.getX() - lastX, 2)
                        + Math.pow(giant.getZ() - lastZ, 2)
        );

        if (movedDistance < 1.0D) {
            stuckTicks++;
        } else {
            stuckTicks = 0;
        }

        lastX = giant.getX();
        lastZ = giant.getZ();

        if (stuckTicks >= 200) {

            System.out.println(
                    "UHAP GIANT STUCK DETECTED"
            );

            teleportNearTarget(
                    giant,
                    target
            );

            stuckTicks = 0;
        }
    }

    private static void teleportNearTarget(
            Giant giant,
            LivingEntity target
    ) {

        if (!(giant.level() instanceof ServerLevel level)) {
            return;
        }

        strikeLightning(
                level,
                giant.getX(),
                giant.getY(),
                giant.getZ()
        );

        double teleportX =
                target.getX()
                        + (level.getRandom().nextInt(20) - 10);

        double teleportZ =
                target.getZ()
                        + (level.getRandom().nextInt(20) - 10);

        int teleportY = level.getHeight(
                Heightmap.Types.MOTION_BLOCKING,
                (int) teleportX,
                (int) teleportZ
        );

        giant.teleportTo(
                teleportX,
                teleportY,
                teleportZ
        );

        strikeLightning(
                level,
                teleportX,
                teleportY,
                teleportZ
        );
    }

    private static void strikeLightning(
            ServerLevel level,
            double x,
            double y,
            double z
    ) {

        LightningBolt lightning =
                (LightningBolt) EntityTypes.LIGHTNING_BOLT.create(
                        level,
                        EntitySpawnReason.EVENT
                );


        if (lightning == null) {
            return;
        }

        lightning.setPos(
                x,
                y,
                z
        );

        level.addFreshEntity(lightning);
    }

    private TrialGiantAIManager() {
    }
}