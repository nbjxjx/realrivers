package com.example.realrivers.mixin;

import com.example.realrivers.Rivers;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiNoiseBiomeSource.class)
public class MultiNoiseBiomeSourceMixin {
    @Inject(method = "getNoiseBiome(IIILnet/minecraft/world/level/biome/Climate$Sampler;)Lnet/minecraft/core/Holder;",
            at = @At("RETURN"), cancellable = true)
    private void realrivers$swapRiver(int x, int y, int z, Climate.Sampler sampler,
                                      CallbackInfoReturnable<Holder<Biome>> cir) {
        Holder<Biome> biome = cir.getReturnValue();
        if (biome.is(Biomes.RIVER)) {
            cir.setReturnValue(Rivers.pick(sampler.sample(x, y, z), biome));
        }
    }

    @Inject(method = "collectPossibleBiomes", at = @At("RETURN"), cancellable = true)
    private void realrivers$addRivers(CallbackInfoReturnable<Stream<Holder<Biome>>> cir) {
        var list = cir.getReturnValue().toList();
        boolean hasRiver = list.stream().anyMatch(b -> b.is(Biomes.RIVER));
        cir.setReturnValue(hasRiver ? Stream.concat(list.stream(), Rivers.all().stream()) : list.stream());
    }
}
