package com.example.realrivers.entity;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class Carp extends Salmon {
    public Carp(EntityType<? extends Salmon> type, Level level) {
        super(type, level);
    }

    // 不能装桶, 否则倒出来会变成原版鲑鱼
    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (player.getItemInHand(hand).is(Items.WATER_BUCKET)) return InteractionResult.PASS;
        return super.mobInteract(player, hand);
    }
}
