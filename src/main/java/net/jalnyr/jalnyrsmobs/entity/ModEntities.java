package net.jalnyr.jalnyrsmobs.entity;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.entity.client.DrugdBruteRenderer;
import net.jalnyr.jalnyrsmobs.entity.client.DrugdMagicanModel;
import net.jalnyr.jalnyrsmobs.entity.custom.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Jalnyrsmobs.MOD_ID);

    public static final RegistryObject<EntityType<CorruptedGuardEntity>> CORRUPTED_GUARD =
            ENTITY_TYPES.register("corrupted_guard", ()-> EntityType.Builder.of(CorruptedGuardEntity::new, MobCategory.MONSTER)
                    .sized(2f, 3f).build("corrupted_guard"));
    public static final RegistryObject<EntityType<DrugdEntity>> DRUGD =
            ENTITY_TYPES.register("drugd", ()-> EntityType.Builder.of(DrugdEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.5f).build("drugd"));
    public static final RegistryObject<EntityType<DrugdBruteEntity>> DRUGD_BRUTE =
            ENTITY_TYPES.register("drugd_brute", ()-> EntityType.Builder.of(DrugdBruteEntity::new, MobCategory.MONSTER)
                    .sized(1f, 1f).build("drugd_brute"));
    public static final RegistryObject<EntityType<DrugdMagicanEntity>> DRUGD_MAGICAN =
            ENTITY_TYPES.register("drugd_magican", ()-> EntityType.Builder.of(DrugdMagicanEntity::new, MobCategory.MONSTER)
                    .sized(2f, 3f).build("drugd_magican"));
    public static final RegistryObject<EntityType<DrugdMasterEntity>> DRUGD_MASTER =
            ENTITY_TYPES.register("drugd_master", ()-> EntityType.Builder.of(DrugdMasterEntity::new, MobCategory.MONSTER)
                    .sized(2f, 3f).build("drugd_master"));
    public static final RegistryObject<EntityType<FallenEyeEntity>> FALLEN_EYE =
            ENTITY_TYPES.register("fallen_eye", ()-> EntityType.Builder.of(FallenEyeEntity::new, MobCategory.MONSTER)
                    .sized(2f, 3f).build("fallen_eye"));
    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
