package com.example.realrivers;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

final class ModSpawns {
    static void init() {
        fish(ModEntities.CARP, 12, 2, 5, Rivers.YANGTZE, Rivers.YELLOW, Rivers.HEILONGJIANG, Biomes.RIVER);
        fish(ModEntities.STURGEON, 1, 1, 1, Rivers.YANGTZE, Rivers.HEILONGJIANG);
        fish(ModEntities.PIRANHA, 8, 3, 6, Rivers.AMAZON);
        fish(ModEntities.ELECTRIC_EEL, 2, 1, 1, Rivers.AMAZON);
        fish(ModEntities.CARP, 4, 1, 3, Rivers.NILE);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Rivers.YANGTZE),
                MobCategory.WATER_CREATURE, ModEntities.PORPOISE, 2, 1, 3);
    }

    @SafeVarargs
    private static void fish(EntityType<?> type, int weight, int min, int max, ResourceKey<Biome>... biomes) {
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(biomes),
                MobCategory.WATER_AMBIENT, type, weight, min, max);
    }
}
