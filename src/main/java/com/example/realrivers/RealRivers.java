package com.example.realrivers;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.resources.Identifier;

public class RealRivers implements ModInitializer {
    public static final String ID = "realrivers";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    @Override
    public void onInitialize() {
        ModEntities.init();
        ModItems.init();
        ServerLifecycleEvents.SERVER_STARTING.register(server -> Rivers.load(server.registryAccess()));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> Rivers.clear());
        ModSpawns.init();
    }
}
