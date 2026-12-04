package com.example.uavmod.entity;

import com.example.uavmod.UavMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, UavMod.MOD_ID);

    public static final RegistryObject<EntityType<BaseDroneEntity>> FPV_DRONE =
            ENTITIES.register("fpv_drone", () -> EntityType.Builder.<BaseDroneEntity>of(
                    (type, level) -> new BaseDroneEntity(type, level, 3.5F, 1.3D, true), MobCategory.MISC)
                    .sized(0.6f, 0.3f).build("fpv_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> SHAHED_DRONE =
            ENTITIES.register("shahed_drone", () -> EntityType.Builder.<BaseDroneEntity>of(
                    (type, level) -> new BaseDroneEntity(type, level, 10.0F, 0.9D, false), MobCategory.MISC)
                    .sized(2.5f, 0.8f).build("shahed_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> LYUTYI_DRONE =
            ENTITIES.register("lyutyi_drone", () -> EntityType.Builder.<BaseDroneEntity>of(
                    (type, level) -> new BaseDroneEntity(type, level, 12.0F, 1.0D, false), MobCategory.MISC)
                    .sized(3.0f, 1.0f).build("lyutyi_drone"));

    public static final RegistryObject<EntityType<BaseDroneEntity>> FP1_DRONE =
            ENTITIES.register("fp1_drone", () -> EntityType.Builder.<BaseDroneEntity>of(
                    (type, level) -> new BaseDroneEntity(type, level, 8.5F, 1.1D, false), MobCategory.MISC)
                    .sized(2.2f, 0.7f).build("fp1_drone"));
}

