package com.example.uavmod.item;

import com.example.uavmod.entity.BaseDroneEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import java.util.UUID;

public class DroneMonitorItem extends Item {
    public DroneMonitorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (level.isClientSide) {
            CompoundTag tag = stack.getTag();
            if (tag != null && tag.hasUUID("LinkedDroneUUID")) {
                UUID droneUUID = tag.getUUID("LinkedDroneUUID");
                for (Entity entity : Minecraft.getInstance().level.entitiesForRendering()) {
                    if (entity.getUUID().equals(droneUUID) && entity instanceof BaseDroneEntity drone) {
                        Minecraft.getInstance().setCameraEntity(drone);
                        player.displayClientMessage(Component.literal("Подключено к камере БПЛА. Нажмите Shift для выхода."), true);
                        return InteractionResultHolder.success(stack);
                    }
                }
            }
            player.displayClientMessage(Component.literal("Привязанный дрон не найден или уничтожен."), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}

