package com.example.realrivers.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Piranha extends Salmon {
    public Piranha(EntityType<? extends Salmon> type, Level level) {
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
        if (!(level() instanceof ServerLevel server) || !isAlive() || tickCount % 20 != 0) return;
        for (Player player : server.getEntitiesOfClass(Player.class, getBoundingBox().inflate(0.8),
                p -> p.isInWater() && !p.isCreative() && !p.isSpectator())) {
            player.hurtServer(server, damageSources().mobAttack(this), 2.0F);
        }
    }
}
