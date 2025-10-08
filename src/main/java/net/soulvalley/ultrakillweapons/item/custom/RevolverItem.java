package net.soulvalley.ultrakillweapons.item.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.windcharge.WindCharge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RevolverItem extends Item {

    private static final int COOLDOWN_TICKS = 20;

    public RevolverItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);

        if (pPlayer.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (!pLevel.isClientSide) {

            Vec3 lookVec = pPlayer.getLookAngle();

            WindCharge windCharge = new WindCharge(EntityType.WIND_CHARGE, pLevel);

            windCharge.setOwner(pPlayer);

            windCharge.setPos(pPlayer.getX(), pPlayer.getEyeY() - 0.1, pPlayer.getZ());

            double speed = 2.0;
            windCharge.shoot(lookVec.x, lookVec.y, lookVec.z, (float)speed, 0.5f);

            pLevel.addFreshEntity(windCharge);
        }

        pLevel.playSound(
                (Player)null,
                pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(),
                SoundEvents.FIRECHARGE_USE,
                SoundSource.PLAYERS,
                1.0F, 1.0F
        );

        pPlayer.getCooldowns().addCooldown(this, COOLDOWN_TICKS);

        return InteractionResultHolder.success(itemstack);
    }
}