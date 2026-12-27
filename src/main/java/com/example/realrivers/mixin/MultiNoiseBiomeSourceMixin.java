package com.example.realrivers.mixin;

import com.example.realrivers.Rivers;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiNoiseBiomeSource.class)
public class MultiNoiseBiomeSourceMixin {
    @Inject(method = {"createResolver", "createResolverForChunk"}, at = @At("RETURN"), cancellable = true)
    private void realrivers$swapRiver(CallbackInfoReturnable<BiomeResolver> cir,
                                      @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) Climate.Sampler sampler) {
        BiomeResolver original = cir.getReturnValue();
        cir.setReturnValue((x, y, z) -> {
            Holder<Biome> biome = original.getNoiseBiome(x, y, z);
            return biome.is(Biomes.RIVER) ? Rivers.pick(sampler.sample(x, y, z), biome) : biome;
        });
    }

    @Inject(method = "collectPossibleBiomes", at = @At("RETURN"), cancellable = true)
    private void realrivers$addRivers(CallbackInfoReturnable<Stream<Holder<Biome>>> cir) {
        var list = cir.getReturnValue().toList();
        boolean hasRiver = list.stream().anyMatch(b -> b.is(Biomes.RIVER));
        cir.setReturnValue(hasRiver ? Stream.concat(list.stream(), Rivers.all().stream()) : list.stream());
    }
}
