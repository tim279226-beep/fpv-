package com.example.uavmod.block;

import com.example.uavmod.entity.BaseDroneEntity;
import com.example.uavmod.entity.ModEntities;
import com.example.uavmod.item.DroneMonitorItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CatapultLauncherBlock extends Block {
    public CatapultLauncherBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide && hand == InteractionHand.MAIN_HAND) {
            ItemStack heldItem = player.getItemInHand(hand);

            // Если в руке монитор — запускаем дрон и привязываем к монитору
            if (heldItem.getItem() instanceof DroneMonitorItem) {
                BaseDroneEntity drone = ModEntities.SHAHED_DRONE.get().create(level);
                if (drone != null) {
                    drone.moveTo(pos.getX() + 0.5, pos.getY() + 1.5, pos.getZ() + 0.5, player.getYRot(), -15.0F);
                    level.addFreshEntity(drone);

                    // Сохраняем UUID дрона в монитор
                    heldItem.getOrCreateTag().putUUID("LinkedDroneUUID", drone.getUUID());
                    player.displayClientMessage(Component.literal("БПЛА запущен с катапульты и привязан к монитору!"), true);
                    return InteractionResult.SUCCESS;
                }
            } else {
                player.displayClientMessage(Component.literal("Возьмите монитор управления в руку для запуска и привязки БПЛА."), true);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}

