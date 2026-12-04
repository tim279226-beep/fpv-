package com.example.uavmod.sound;

import com.example.uavmod.UavMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, UavMod.MOD_ID);

    public static final RegistryObject<SoundEvent> FPV_BUZZ = registerSoundEvent("fpv_buzz");
    public static final RegistryObject<SoundEvent> SHAHED_ENGINE = registerSoundEvent("shahed_engine");

    private static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(UavMod.MOD_ID, name)));
    }
}

