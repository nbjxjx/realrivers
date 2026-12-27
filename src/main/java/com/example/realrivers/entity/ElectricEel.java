package com.example.realrivers.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class ElectricEel extends Salmon {
    public ElectricEel(EntityType<? extends Salmon> type, Level level) {
        super(type, level);
    }

    // 不能装桶, 否则倒出来会变成原版鲑鱼
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player.getItemInHand(hand).is(Items.WATER_BUCKET)) return InteractionResult.PASS;
        return super.mobInteract(player, hand);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!(level() instanceof ServerLevel server) || !isAlive() || tickCount % 60 != 0) return;
        for (Player player : server.getEntitiesOfClass(Player.class, getBoundingBox().inflate(3.0),
                p -> p.isInWater() && !p.isCreative() && !p.isSpectator())) {
            player.hurtServer(server, damageSources().mobAttack(this), 3.0F);
            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 2));
        }
    }
}
