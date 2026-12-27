package com.titanworkshop;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.item.Item;

public class TitanWorkshop implements ModInitializer {
    public static final String MOD_ID = "titanworkshop";
    public static EntityType<TitanEntity> TITAN;

    @Override
    public void onInitialize() {
        ResourceKey<EntityType<?>> titanKey = ResourceKey.create(Registries.ENTITY_TYPE, id("titan"));
        TITAN = Registry.register(BuiltInRegistries.ENTITY_TYPE, titanKey,
                EntityType.Builder.of(TitanEntity::new, MobCategory.MISC)
                        .sized(1.4F, 2.7F)
                        .build(titanKey));

        FabricDefaultAttributeRegistry.register(TITAN, IronGolem.createAttributes()
                .add(Attributes.MAX_HEALTH, 300.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.SCALE, 2.0)
                .add(Attributes.STEP_HEIGHT, 1.5)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0));

        ResourceKey<Item> watchKey = ResourceKey.create(Registries.ITEM, id("titan_watch"));
        Item watch = Registry.register(BuiltInRegistries.ITEM, watchKey,
                new TitanWatchItem(new Item.Properties().setId(watchKey).stacksTo(1)));

        // Hotkey call: only works if the player carries the watch
        PayloadTypeRegistry.playC2S().register(CallTitanPayload.TYPE, CallTitanPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(CallTitanPayload.TYPE, (payload, context) -> {
            ServerPlayer player = context.player();
            Inventory inventory = player.getInventory();
            for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
                ItemStack stack = inventory.getItem(slot);
                if (stack.is(watch)) {
                    TitanWatchItem.summon(player.level(), player, stack);
                    return;
                }
            }
        });
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
