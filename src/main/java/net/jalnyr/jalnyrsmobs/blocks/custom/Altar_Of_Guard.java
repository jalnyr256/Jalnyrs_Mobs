package net.jalnyr.jalnyrsmobs.blocks.custom;

import net.jalnyr.jalnyrsmobs.blocks.entity.AltarOfGuard_Block_Entity;
import net.jalnyr.jalnyrsmobs.blocks.entity.AltarOfSwamps_Block_Entity;
import net.jalnyr.jalnyrsmobs.blocks.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class Altar_Of_Guard extends BaseEntityBlock {
    public Altar_Of_Guard(Properties copy) {
        super(Properties.of());
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AltarOfGuard_Block_Entity(pos, state);
    }


    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level p_152180_, BlockState p_152181_, BlockEntityType<T> p_152182_) {
        return createTickerHelper(p_152182_, ModBlockEntities.ALTAR_OF_GUARD_BLOCK_ENTITY.get(), AltarOfGuard_Block_Entity::commonTick);
    }
}