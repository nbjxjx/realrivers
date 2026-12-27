package com.example.realrivers;

import com.example.realrivers.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.dolphin.Dolphin;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
    public static final EntityType<Carp> CARP = register("carp",
            EntityType.Builder.of(Carp::new, MobCategory.WATER_AMBIENT).sized(0.7F, 0.4F));
    public static final EntityType<Piranha> PIRANHA = register("piranha",
            EntityType.Builder.of(Piranha::new, MobCategory.WATER_AMBIENT).sized(0.5F, 0.35F));
    public static final EntityType<ElectricEel> ELECTRIC_EEL = register("electric_eel",
            EntityType.Builder.of(ElectricEel::new, MobCategory.WATER_AMBIENT).sized(0.9F, 0.4F));
    public static final EntityType<Sturgeon> STURGEON = register("sturgeon",
            EntityType.Builder.of(Sturgeon::new, MobCategory.WATER_AMBIENT).sized(0.9F, 0.5F));
    public static final EntityType<Porpoise> PORPOISE = register("porpoise",
            EntityType.Builder.of(Porpoise::new, MobCategory.WATER_CREATURE).sized(0.8F, 0.5F));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, RealRivers.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    private static <T extends Mob> void water(EntityType<T> type) {
        SpawnPlacements.register(type, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (t, level, reason, pos, random) -> level.getFluidState(pos).is(FluidTags.WATER));
    }

    static void init() {
        FabricDefaultAttributeRegistry.register(CARP, AbstractFish.createAttributes());
        water(CARP);
        FabricDefaultAttributeRegistry.register(PIRANHA, AbstractFish.createAttributes().add(Attributes.SCALE, 0.7));
        water(PIRANHA);
        FabricDefaultAttributeRegistry.register(ELECTRIC_EEL, AbstractFish.createAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.SCALE, 1.3));
        water(ELECTRIC_EEL);
        FabricDefaultAttributeRegistry.register(STURGEON, AbstractFish.createAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.SCALE, 2.0));
        water(STURGEON);
        FabricDefaultAttributeRegistry.register(PORPOISE, Dolphin.createAttributes().add(Attributes.SCALE, 0.8));
        water(PORPOISE);
    }
}
