package net.jalnyr.jalnyrsmobs.blocks.entity;


import net.jalnyr.jalnyrsmobs.blocks.ModBlocks;
import net.jalnyr.jalnyrsmobs.entity.ModEntities;
import net.jalnyr.jalnyrsmobs.entity.custom.DrugdMasterEntity;
import net.jalnyr.jalnyrsmobs.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;


public class AltarOfSwamps_Block_Entity extends BlockEntity {
    protected static final int SHORT_RANGE = 6;

    protected boolean spawnedBoss = false;

    public AltarOfSwamps_Block_Entity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ALTAR_OF_SWAMPS_BLOCK_ENTITY.get(), pos, state);
    }

    public static void commonTick(Level level, BlockPos pos, BlockState state, AltarOfSwamps_Block_Entity entity) {
        entity.tick(level,pos,state,entity);
    }

    public boolean anyPlayerInRange(Level level,BlockPos pos) {
        return level.hasNearbyAlivePlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, getRange());
    }
    public void tick(Level level, BlockPos pos, BlockState state, AltarOfSwamps_Block_Entity te) {
        if (spawnedBoss || !anyPlayerInRange(level,pos)) {
            return;
        }
        if (level instanceof ServerLevel serverLevel) {
            if (level.getDifficulty() != Difficulty.PEACEFUL) {
                if (spawnMyBoss(serverLevel, pos)) {
                    level.destroyBlock(pos, false);
                    spawnedBoss = true;
                }
            }
        }
    }

    protected boolean spawnMyBoss(ServerLevel serverLevel, BlockPos pos) {
        Vec3 vec3 = Vec3.atLowerCornerWithOffset(pos, 0.5, 0, 0.5);
        DrugdMasterEntity entity = ModEntities.DRUGD_MASTER.get().create(serverLevel);


        if (entity != null) {
            entity.setPos(vec3);
            entity.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(worldPosition), MobSpawnType.SPAWNER, null, null);

            return serverLevel.addFreshEntity(entity);
        }
        return false;
    }


    protected int getRange() {
        return SHORT_RANGE;
    }

}
