package net.jalnyr.jalnyrsmobs.item;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.entity.ModEntities;
import net.jalnyr.jalnyrsmobs.item.custom.DrugdStaffItem;
import net.jalnyr.jalnyrsmobs.item.custom.FistItem;
import net.jalnyr.jalnyrsmobs.item.custom.MasterStaffItem;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Jalnyrsmobs.MOD_ID);
    public static final RegistryObject<Item> GUARD_FISTS = ITEMS.register("guard_fists",
            ()-> new FistItem(Tiers.NETHERITE, 4, -2.4F, new Item.Properties().setNoRepair()));
    public static final RegistryObject<Item> MASTER_STAFF = ITEMS.register("master_staff",
            ()-> new MasterStaffItem(Tiers.NETHERITE, 5, -2.4F, new Item.Properties().setNoRepair()));
    public static final RegistryObject<Item> DRUGD_STAFF = ITEMS.register("drugd_staff",
            ()-> new DrugdStaffItem(Tiers.NETHERITE, 3, -2.4F, new Item.Properties().setNoRepair()));
    public static final RegistryObject<Item> DRUGD_LEG = ITEMS.register("drugd_leg",
            ()-> new Item(new Item.Properties().food(ModFoods.DRUGD_TAIL)));
    public static final RegistryObject<Item> DRUGD_BRUTE_SCALE = ITEMS.register("drugd_brute_scale",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CORRUPTED_GUARD_SPAWN_EGG = ITEMS.register("corrupted_guard_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.CORRUPTED_GUARD, 0x1e3630, 0xc6d1c5, new Item.Properties()));
    public static final RegistryObject<Item> DRUGD_SPAWN_EGG = ITEMS.register("drugd_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.DRUGD, 0x1e2437, 0xc6d1c5, new Item.Properties()));
    public static final RegistryObject<Item> DRUGD_BRUTE_SPAWN_EGG = ITEMS.register("drugd_brute_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.DRUGD_BRUTE, 0x1e8636, 0xc6d1c5, new Item.Properties()));
    public static final RegistryObject<Item> DRUGD_MAGICAN_SPAWN_EGG = ITEMS.register("drugd_magican_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.DRUGD_MAGICAN, 0x1e9610, 0xc6d1c5, new Item.Properties()));
    public static final RegistryObject<Item> DRUGD_MASTER_SPAWN_EGG = ITEMS.register("drugd_master_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.DRUGD_MASTER, 0x1e3680, 0xc6d1c5, new Item.Properties()));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
