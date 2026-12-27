package com.titanworkshop;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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
        Registry.register(BuiltInRegistries.ITEM, watchKey,
                new TitanWatchItem(new Item.Properties().setId(watchKey).stacksTo(1)));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
