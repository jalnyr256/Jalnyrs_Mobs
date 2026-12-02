package net.jalnyr.jalnyrsmobs.blocks.custom;

import net.jalnyr.jalnyrsmobs.blocks.entity.AltarOfSwamps_Block_Entity;
import net.jalnyr.jalnyrsmobs.blocks.entity.AltarOfSwamps_Little_Block_Entity;
import net.jalnyr.jalnyrsmobs.blocks.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class Altar_Of_Swamp_Little extends BaseEntityBlock {
    public Altar_Of_Swamp_Little(Properties copy) {
        super(Properties.of());
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AltarOfSwamps_Little_Block_Entity(pos, state);
    }


    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level p_152180_, BlockState p_152181_, BlockEntityType<T> p_152182_) {
        return createTickerHelper(p_152182_, ModBlockEntities.ALTAR_OF_SWAMPS_LITTLE_BLOCK_ENTITY.get(), AltarOfSwamps_Little_Block_Entity::commonTick);
    }
}