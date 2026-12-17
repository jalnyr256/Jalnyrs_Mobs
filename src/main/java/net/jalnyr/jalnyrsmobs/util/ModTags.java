package net.jalnyr.jalnyrsmobs.util;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        private static TagKey<Block> tag(String name) {
            return BlockTags.create(new ResourceLocation(Jalnyrsmobs.MOD_ID, name));
        }
    }
    private static TagKey<EntityType<?>> registerEntityTag(String name) {
        return TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation(Jalnyrsmobs.MOD_ID, name));

    }
    public static final TagKey<EntityType<?>> TEAM_DRUGD = registerEntityTag("team_drugd");
    public static class Items {

    }
}
