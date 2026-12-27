package com.infinitystones;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Box;

import java.util.List;
import java.util.Map;

public class InfinityStonesMod implements ModInitializer {

    @Override
    public void onInitialize() {
        ModItems.register();

        ServerTickEvents.END_WORLD_TICK.register(this::onWorldTick);
    }

    private void onWorldTick(ServerWorld world) {
        if (world.getTime() % 4 != 0) {
            return;
        }

        Box bounds = new Box(-30000000, -128, -30000000, 30000000, 512, 30000000);
        List<ItemEntity> items = world.getEntitiesByClass(ItemEntity.class, bounds, item -> !item.isRemoved());

        for (ItemEntity itemEntity : items) {
            ItemStack stack = itemEntity.getStack();
            StoneType matchedStone = findStoneType(stack.getItem());
            if (matchedStone != null) {
                StoneDropParticles.spawnForStone(itemEntity, matchedStone);
            }
        }
    }

    private StoneType findStoneType(Item item) {
        for (Map.Entry<StoneType, Item> entry : ModItems.STONES.entrySet()) {
            if (entry.getValue() == item) {
                return entry.getKey();
            }
        }
        return null;
    }
}
