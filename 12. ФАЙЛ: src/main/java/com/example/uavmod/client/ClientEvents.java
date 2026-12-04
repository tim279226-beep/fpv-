package com.example.uavmod.client;

import com.example.uavmod.UavMod;
import com.example.uavmod.entity.BaseDroneEntity;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = UavMod.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && mc.getCameraEntity() instanceof BaseDroneEntity drone) {
                // Возврат камеры игроку при нажатии Shift или уничтожении дрона
                if (mc.options.keyShift.isDown() || !drone.isAlive()) {
                    mc.setCameraEntity(mc.player);
                } else {
                    // Передача поворотов мыши игрока дрону
                    drone.setYRot(mc.player.getYRot());
                    drone.setXRot(mc.player.getXRot());
                }
            }
        }
    }
}