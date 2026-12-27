package com.infinitystones;

import net.minecraft.entity.ItemEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

public class StoneDropParticles {

    public static void spawnForStone(ItemEntity itemEntity, StoneType stone) {
        if (!(itemEntity.getWorld() instanceof ServerWorld world)) {
            return;
        }

        Vec3d pos = itemEntity.getPos();
        DustParticleEffect effect = new DustParticleEffect(stone.color, 1.2f);

        world.spawnParticles(
                effect,
                pos.x,
                pos.y + 0.15,
                pos.z,
                6,
                0.15,
                0.15,
                0.15,
                0.02
        );
    }
}
