package com.titanworkshop;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.IronGolemRenderer;

public class TitanWorkshopClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Temporary look: a giant iron golem
        EntityRendererRegistry.register(TitanWorkshop.TITAN, IronGolemRenderer::new);
    }
}
