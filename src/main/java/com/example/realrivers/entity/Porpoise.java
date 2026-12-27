package com.example.realrivers.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.dolphin.Dolphin;
import net.minecraft.world.level.Level;

/** 长江江豚: 下雨时频繁跃出水面("江豚拜风")。 */
public class Porpoise extends Dolphin {
    public Porpoise(EntityType<? extends Dolphin> type, Level level) {
        super(type, level);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide() && isInWater() && level().isRaining()
                && level().getBlockState(blockPosition().above()).isAir() && random.nextInt(60) == 0) {
            setDeltaMovement(getDeltaMovement().add(0.0, 0.6, 0.0));
        }
    }
}
