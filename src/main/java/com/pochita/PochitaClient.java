package com.pochita;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class PochitaMod implements ModInitializer {
    public static final String MOD_ID = "pochita";

    public static final EntityType<PochitaEntity> POCHITA = entity("pochita",
            EntityType.Builder.of(PochitaEntity::new, MobCategory.CREATURE).sized(0.7f, 0.7f));
    public static final EntityType<ChainsawHumanEntity> CHAINSAW_HUMAN = entity("chainsaw_human",
            EntityType.Builder.of(ChainsawHumanEntity::new, MobCategory.CREATURE).sized(0.7f, 2.0f));

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> entity(String name, EntityType.Builder<T> b) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, b.build(key));
    }

    private static void egg(String name, EntityType<? extends net.minecraft.world.entity.Mob> type) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name + "_spawn_egg"));
        Registry.register(BuiltInRegistries.ITEM, key,
                new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(type)));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(POCHITA, PochitaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CHAINSAW_HUMAN, ChainsawHumanEntity.createAttributes());
        egg("pochita", POCHITA);
        egg("chainsaw_human", CHAINSAW_HUMAN);
    }
  }
