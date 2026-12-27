package com.example.realrivers;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

public final class Rivers {
    public static final ResourceKey<Biome> YANGTZE = key("yangtze_river");
    public static final ResourceKey<Biome> YELLOW = key("yellow_river");
    public static final ResourceKey<Biome> AMAZON = key("amazon_river");
    public static final ResourceKey<Biome> NILE = key("nile_river");
    public static final ResourceKey<Biome> HEILONGJIANG = key("heilongjiang_river");

    private static volatile List<Holder<Biome>> loaded = List.of();

    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, RealRivers.id(name));
    }

    static void load(HolderLookup.Provider registries) {
        var biomes = registries.lookupOrThrow(Registries.BIOME);
        List<Holder<Biome>> list = new ArrayList<>();
        for (var key : List.of(YANGTZE, YELLOW, AMAZON, NILE, HEILONGJIANG)) {
            list.add(biomes.getOrThrow(key));
        }
        loaded = List.copyOf(list);
    }

    static void clear() {
        loaded = List.of();
    }

    public static List<Holder<Biome>> all() {
        return loaded;
    }

    /** 按气候把原版河流分给现实中的五条大河。 */
    public static Holder<Biome> pick(Climate.TargetPoint point, Holder<Biome> fallback) {
        if (loaded.isEmpty()) return fallback;
        float temp = Climate.unquantizeCoord(point.temperature());
        float wet = Climate.unquantizeCoord(point.humidity());
        if (temp < -0.15F) return loaded.get(4);                    // 寒冷: 黑龙江
        if (temp > 0.55F) return loaded.get(wet < 0.0F ? 3 : 2);    // 炎热: 尼罗河 / 亚马逊
        if (temp > 0.2F && wet > 0.1F) return loaded.get(2);        // 暖湿: 亚马逊
        return loaded.get(wet < -0.1F ? 1 : 0);                     // 偏干: 黄河, 否则长江
    }
}
