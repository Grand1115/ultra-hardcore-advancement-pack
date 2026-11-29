package io.uhap.item;

import io.uhap.UltraHardcoreAdvancementPack;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class UHAPItemRegistry {

    public static Item registerItem(
            String name,
            Function<Item.Properties, Item> itemFactory
    ) {
        ResourceKey<Item> key = ResourceKey.create(
                BuiltInRegistries.ITEM.key(),
                Identifier.fromNamespaceAndPath(
                        UltraHardcoreAdvancementPack.MOD_ID,
                        name
                )
        );

        Item item = itemFactory.apply(
                new Item.Properties().setId(key)
        );

        return Registry.register(
                BuiltInRegistries.ITEM,
                key,
                item
        );
    }
}