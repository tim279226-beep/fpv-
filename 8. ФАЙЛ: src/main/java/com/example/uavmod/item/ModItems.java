package com.example.uavmod.item;

import com.example.uavmod.UavMod;
import com.example.uavmod.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, UavMod.MOD_ID);

    public static final RegistryObject<Item> DRONE_MONITOR =
            ITEMS.register("drone_monitor", () -> new DroneMonitorItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> CATAPULT_LAUNCHER_ITEM =
            ITEMS.register("catapult_launcher", () -> new BlockItem(ModBlocks.CATAPULT_LAUNCHER.get(), new Item.Properties()));
}

