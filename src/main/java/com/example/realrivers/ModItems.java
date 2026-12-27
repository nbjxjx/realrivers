package com.example.realrivers;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item RAW_CARP = register("raw_carp", new Item.Properties().food(food(2, 0.1F)));
    public static final Item COOKED_CARP = register("cooked_carp", new Item.Properties().food(food(6, 0.8F)));
    public static final Item RAW_PIRANHA = register("raw_piranha", new Item.Properties().food(food(2, 0.1F)));
    public static final Item COOKED_PIRANHA = register("cooked_piranha", new Item.Properties().food(food(5, 0.6F)));
    public static final Item ELECTRIC_ORGAN = register("electric_organ", new Item.Properties());

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, RealRivers.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(RAW_CARP);
            entries.accept(COOKED_CARP);
            entries.accept(RAW_PIRANHA);
            entries.accept(COOKED_PIRANHA);
            entries.accept(ELECTRIC_ORGAN);
        });
    }
}
