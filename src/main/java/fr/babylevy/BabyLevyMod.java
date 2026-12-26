package fr.babylevy;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class BabyLevyMod implements ModInitializer {
    public static final String MOD_ID = "babylevy";

    public static final EntityType<BabyLevyEntity> BABY_LEVY = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            new ResourceLocation(MOD_ID, "baby_levy"),
            FabricEntityTypeBuilder.create(MobCategory.MONSTER, BabyLevyEntity::new)
                    .dimensions(EntityDimensions.fixed(0.9f, 1.8f))
                    .build()
    );

    public static final Item BABY_LEVY_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            new ResourceLocation(MOD_ID, "baby_levy_spawn_egg"),
            new SpawnEggItem(BABY_LEVY, 0x222222, 0xFF0055, new Item.Properties())
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(BABY_LEVY, BabyLevyEntity.createAttributes());
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(BABY_LEVY_EGG));
    }
}
