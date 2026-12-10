package net.jalnyr.jalnyrsmobs.blocks.entity;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.blocks.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Jalnyrsmobs.MOD_ID);

    public static final RegistryObject<BlockEntityType<AltarOfSwamps_Block_Entity>> ALTAR_OF_SWAMPS_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("altar_of_swamps", () ->
                    BlockEntityType.Builder.of(AltarOfSwamps_Block_Entity::new,
                            net.jalnyr.jalnyrsmobs.blocks.ModBlocks.ALTAR_OF_SWAMPS.get()).build(null));
    public static final RegistryObject<BlockEntityType<AltarOfGuard_Block_Entity>> ALTAR_OF_GUARD_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("altar_of_guard", () ->
                    BlockEntityType.Builder.of(AltarOfGuard_Block_Entity::new,
                            ModBlocks.ALTAR_OF_GUARD.get()).build(null));

    public static final RegistryObject<BlockEntityType<AltarOfSwamps_Little_Block_Entity>> ALTAR_OF_SWAMPS_LITTLE_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("altar_of_swamps_little", () ->
                    BlockEntityType.Builder.of(AltarOfSwamps_Little_Block_Entity::new,
                            net.jalnyr.jalnyrsmobs.blocks.ModBlocks.ALTAR_OF_SWAMPS.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
