package net.jalnyr.jalnyrsmobs.blocks;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.blocks.custom.Altar_Of_Guard;
import net.jalnyr.jalnyrsmobs.blocks.custom.Altar_Of_Swamp;
import net.jalnyr.jalnyrsmobs.blocks.custom.Altar_Of_Swamp_Little;
import net.jalnyr.jalnyrsmobs.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Jalnyrsmobs.MOD_ID);

    public static final RegistryObject<Block> SWAMPSTONE = registerBlock("swampstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_ORE)));
    public static final RegistryObject<Block> ALTAR_OF_SWAMPS = registerBlock("altar_of_swamps",
            () -> new Altar_Of_Swamp(BlockBehaviour.Properties.copy(Blocks.IRON_ORE)));
    public static final RegistryObject<Block> ALTAR_OF_GUARD = registerBlock("altar_of_guard",
            () -> new Altar_Of_Guard(BlockBehaviour.Properties.copy(Blocks.IRON_ORE)));
    public static final RegistryObject<Block> ALTAR_OF_SWAMPS_LITTLE = registerBlock("altar_of_swamps_little",
            () -> new Altar_Of_Swamp_Little(BlockBehaviour.Properties.copy(Blocks.IRON_ORE)));

    private static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}