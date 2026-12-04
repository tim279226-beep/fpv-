package com.example.uavmod;

import com.example.uavmod.block.ModBlocks;
import com.example.uavmod.entity.ModEntities;
import com.example.uavmod.item.ModItems;
import com.example.uavmod.sound.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import software.bernie.geckolib.GeckoLib;

@Mod(UavMod.MOD_ID)
public class UavMod {
    public static final String MOD_ID = "uavmod";

    public UavMod() {
        GeckoLib.initialize();
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
    }
}

