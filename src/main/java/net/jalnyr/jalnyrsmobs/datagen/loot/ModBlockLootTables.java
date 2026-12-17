package net.jalnyr.jalnyrsmobs.datagen.loot;

import net.jalnyr.jalnyrsmobs.blocks.ModBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.SWAMPSTONE.get());
        this.dropSelf(ModBlocks.ALTAR_OF_SWAMPS.get());
        this.dropSelf(ModBlocks.ALTAR_OF_SWAMPS_LITTLE.get());
        this.dropSelf(ModBlocks.ALTAR_OF_GUARD.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}