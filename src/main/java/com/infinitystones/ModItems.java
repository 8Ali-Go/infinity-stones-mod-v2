package com.infinitystones;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.Map;

public class ModItems {
    public static final String MOD_ID = "infinitystones";
    public static final Map<StoneType, Item> STONES = new EnumMap<>(StoneType.class);

    public static void register() {
        for (StoneType type : StoneType.values()) {
            Identifier id = Identifier.of(MOD_ID, type.id);
            Item item = Registry.register(Registries.ITEM, id, new Item(new Item.Settings()));
            STONES.put(type, item);
        }
    }
}
