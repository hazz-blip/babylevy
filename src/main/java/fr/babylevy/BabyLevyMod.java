package fr.babylevy;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;

public class BabyLevyMod implements ModInitializer {
    public static final String MOD_ID = "babylevy";

    public static final ResourceKey<EntityType<?>> ENTITY_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "baby_levy"));

    public static final EntityType<BabyLevyEntity> BABY_LEVY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ENTITY_KEY,
            EntityType.Builder.of(BabyLevyEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 1.8f)
                    .build(ENTITY_KEY));

    public static final ResourceKey<Item> EGG_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "baby_levy_spawn_egg"));

    public static final Item BABY_LEVY_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            EGG_KEY,
            new Item(new Item.Properties().setId(EGG_KEY).spawnEgg(BABY_LEVY)));

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(BABY_LEVY, BabyLevyEntity.createAttributes());
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(BABY_LEVY_EGG));
    }
}
