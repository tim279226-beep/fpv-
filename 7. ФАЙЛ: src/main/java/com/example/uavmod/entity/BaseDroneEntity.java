package com.example.uavmod.entity;

import com.example.uavmod.sound.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class BaseDroneEntity extends Projectile implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private float explosionPower;
    private double speed;
    private boolean isQuadcopter;
    private int soundTickCounter = 0;

    public BaseDroneEntity(EntityType<? extends Projectile> type, Level level) {
        this(type, level, 4.0F, 0.8D, true);
    }

    public BaseDroneEntity(EntityType<? extends Projectile> type, Level level, float explosionPower, double speed, boolean isQuadcopter) {
        super(type, level);
        this.explosionPower = explosionPower;
        this.speed = speed;
        this.isQuadcopter = isQuadcopter;
    }

    @Override
    public void tick() {
        super.tick();

        // Движение по вектору взгляда/курса
        Vec3 lookVec = this.getLookAngle();
        this.setDeltaMovement(lookVec.scale(speed));
        this.move(MoverType.SELF, this.getDeltaMovement());

        // Проигрывание звука двигателя каждые 20 тиков (1 секунда)
        if (!this.level().isClientSide) {
            soundTickCounter++;
            if (soundTickCounter >= 20) {
                soundTickCounter = 0;
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                        isQuadcopter ? ModSounds.FPV_BUZZ.get() : ModSounds.SHAHED_ENGINE.get(),
                        SoundSource.HOSTILE, 2.0F, 1.0F);
            }
        }

        // Проверка столкновений
        HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitResult.getType() != HitResult.Type.MISS) {
            this.onHit(hitResult);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), explosionPower, Level.ExplosionInteraction.TNT);
            this.discard();
        }
    }

    @Override
    protected void defineSynchedData() {}

    // Анимация винтов через GeckoLib
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, state ->
                state.setAndContinue(RawAnimation.begin().thenLoop("animation.drone.fly"))));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}

