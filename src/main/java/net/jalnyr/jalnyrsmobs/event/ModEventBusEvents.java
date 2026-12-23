package net.jalnyr.jalnyrsmobs.event;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.jalnyr.jalnyrsmobs.entity.ModEntities;
import net.jalnyr.jalnyrsmobs.entity.custom.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Jalnyrsmobs.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.CORRUPTED_GUARD.get(), CorruptedGuardEntity.CreateAttributes().build());
        event.put(ModEntities.DRUGD.get(), DrugdEntity.CreateAttributes().build());
        event.put(ModEntities.DRUGD_BRUTE.get(), DrugdBruteEntity.CreateAttributes().build());
        event.put(ModEntities.DRUGD_MAGICAN.get(), DrugdMagicanEntity.CreateAttributes().build());
        event.put(ModEntities.DRUGD_MASTER.get(), DrugdMasterEntity.CreateAttributes().build());
        event.put(ModEntities.FALLEN_EYE.get(), FallenEyeEntity.CreateAttributes().build());
    }
}
