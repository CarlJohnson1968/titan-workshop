package com.titanworkshop;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class TitanEntity extends IronGolem {
    public TitanEntity(EntityType<? extends IronGolem> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        // No AI: the robot only moves when you drive it
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        // Iron ingots still repair it
        if (player.getItemInHand(hand).is(Items.IRON_INGOT) || isVehicle()) {
            return super.mobInteract(player, hand);
        }
        if (!level().isClientSide()) {
            player.startRiding(this);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof Player player ? player : null;
    }

    @Override
    protected void tickRidden(Player player, Vec3 input) {
        super.tickRidden(player, input);
        TitanConfig config = TitanConfig.INSTANCE;
        float yaw = config.cameraSteering
                ? player.getYRot()
                : getYRot() - player.xxa * config.turnSpeed;
        setRot(yaw, player.getXRot() * 0.5F);
        yRotO = yBodyRot = yHeadRot = getYRot();
    }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 input) {
        float strafe = TitanConfig.INSTANCE.cameraSteering ? player.xxa * 0.5F : 0.0F;
        return new Vec3(strafe, 0.0, player.zza);
    }

    @Override
    protected float getRiddenSpeed(Player player) {
        return (float) getAttributeValue(Attributes.MOVEMENT_SPEED)
                * TitanConfig.INSTANCE.driveSpeed / 100.0F;
    }
}
