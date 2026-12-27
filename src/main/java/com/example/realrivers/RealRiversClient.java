package com.example.realrivers;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.DolphinRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.SalmonRenderer;
import net.minecraft.client.renderer.entity.state.DolphinRenderState;
import net.minecraft.client.renderer.entity.state.SalmonRenderState;
import net.minecraft.resources.Identifier;

public class RealRiversClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(ModEntities.CARP, c -> new FishRenderer(c, "carp"));
        EntityRenderers.register(ModEntities.PIRANHA, c -> new FishRenderer(c, "piranha"));
        EntityRenderers.register(ModEntities.ELECTRIC_EEL, c -> new FishRenderer(c, "electric_eel"));
        EntityRenderers.register(ModEntities.STURGEON, c -> new FishRenderer(c, "sturgeon"));
        EntityRenderers.register(ModEntities.PORPOISE, c -> new PorpoiseRenderer(c, "porpoise"));
    }

    private static final class FishRenderer extends SalmonRenderer {
        private final Identifier texture;

        FishRenderer(EntityRendererProvider.Context context, String name) {
            super(context);
            this.texture = RealRivers.id("textures/entity/" + name + ".png");
        }

        @Override
        public Identifier getTextureLocation(SalmonRenderState state) {
            return texture;
        }
    }

    private static final class PorpoiseRenderer extends DolphinRenderer {
        private final Identifier texture;

        PorpoiseRenderer(EntityRendererProvider.Context context, String name) {
            super(context);
            this.texture = RealRivers.id("textures/entity/" + name + ".png");
        }

        @Override
        public Identifier getTextureLocation(DolphinRenderState state) {
            return texture;
        }
    }
}
