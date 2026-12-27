package com.example.realrivers.entity;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Sturgeon extends Salmon {
    public Sturgeon(EntityType<? extends Salmon> type, Level level) {
        super(type, level);
    }

    // 不能装桶, 否则倒出来会变成原版鲑鱼
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player.getItemInHand(hand).is(Items.WATER_BUCKET)) return InteractionResult.PASS;
        return super.mobInteract(player, hand);
    }

    // 保护动物: 杀死它的玩家会受到惩罚
    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!level().isClientSide() && source.getEntity() instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.UNLUCK, 20 * 600));
            player.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 20 * 15));
        }
    }
}
