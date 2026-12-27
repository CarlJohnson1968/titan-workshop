package com.titanworkshop;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.entity.IronGolemRenderer;
import org.lwjgl.glfw.GLFW;

public class TitanWorkshopClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Temporary look: a giant iron golem
        EntityRendererRegistry.register(TitanWorkshop.TITAN, IronGolemRenderer::new);

        KeyMapping.Category category = KeyMapping.Category.register(TitanWorkshop.id("main"));
        KeyMapping callKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.titanworkshop.call", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (callKey.consumeClick()) {
                if (client.player != null) {
                    ClientPlayNetworking.send(CallTitanPayload.INSTANCE);
                }
            }
        });
    }
}
