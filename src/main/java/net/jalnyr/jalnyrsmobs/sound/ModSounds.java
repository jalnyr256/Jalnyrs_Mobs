package net.jalnyr.jalnyrsmobs.sound;

import net.jalnyr.jalnyrsmobs.Jalnyrsmobs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Jalnyrsmobs.MOD_ID);

    public static final RegistryObject<SoundEvent> HIT = registerSoundEvents("hit");
    public static final RegistryObject<SoundEvent> STOMP = registerSoundEvents("stomp");
    public static final RegistryObject<SoundEvent> WOOSH = registerSoundEvents("woosh");
    public static final RegistryObject<SoundEvent> WOOD = registerSoundEvents("wood");
    public static final RegistryObject<SoundEvent> DEATH = registerSoundEvents("death");
    public static final RegistryObject<SoundEvent> METAL = registerSoundEvents("metal");
    public static final RegistryObject<SoundEvent> BOSS_MUSIC = registerSoundEvents("boss_music");

    public static final ForgeSoundType DRUGD_MASTER_SOUNDS = new ForgeSoundType(1f, 1f,
            ModSounds.DEATH, ModSounds.DEATH, ModSounds.DEATH, ModSounds.DEATH, ModSounds.DEATH);

    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, ()-> SoundEvent.createVariableRangeEvent(new ResourceLocation(Jalnyrsmobs.MOD_ID, name)));
    }

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }
}
