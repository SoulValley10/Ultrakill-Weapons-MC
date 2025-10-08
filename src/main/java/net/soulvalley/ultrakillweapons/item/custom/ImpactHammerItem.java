package net.soulvalley.ultrakillweapons.item.custom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class ImpactHammerItem extends Item {
    public ImpactHammerItem(Properties properties) {
        super(properties);
    }




    private static final double BASE_DAMAGE = 4.0;
    private static final double SCALING_FACTOR = 8.0;

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker.level().isClientSide()) {
            // Return early on the client, logic must run on the server.
            return true;
        }
        Vec3 movement = attacker.getDeltaMovement();
        double speed = movement.length();
        double finalDamage = BASE_DAMAGE + (speed * SCALING_FACTOR);

        DamageSource source = attacker.damageSources().source(DamageTypes.PLAYER_ATTACK, attacker);

        target.hurt(source, (float)finalDamage);

        final double KNOCKBACK_THRESHOLD = 1;

        if (finalDamage >= KNOCKBACK_THRESHOLD) {
            final double KNOCKBACK_STRENGTH = 0.5;

            double reverseX = -movement.x * KNOCKBACK_STRENGTH;
            double reverseZ = -movement.z * KNOCKBACK_STRENGTH;

            attacker.setDeltaMovement(reverseX, 0.5, reverseZ);
        }
        return true;

    }

    private static final int COOLDOWN_TICKS = 60;

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);

        if (pPlayer.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(itemstack);
        }

        if (!pLevel.isClientSide) {

            Vec3 lookVec = pPlayer.getLookAngle();

            LargeFireball largeFireball = new LargeFireball(EntityType.FIREBALL, pLevel);

            largeFireball.setOwner(pPlayer);

            largeFireball.setPos(pPlayer.getX(), pPlayer.getEyeY() - 0.1, pPlayer.getZ());

            double speed = 0.01;
            largeFireball.shoot(lookVec.x, lookVec.y, lookVec.z, (float) speed, 0.5f);

            pLevel.addFreshEntity(largeFireball);
        }

        pLevel.playSound(
                (Player) null,
                pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(),
                SoundEvents.FIRECHARGE_USE,
                SoundSource.PLAYERS,
                1.0F, 1.0F
        );

        pPlayer.getCooldowns().addCooldown(this, COOLDOWN_TICKS);

        return InteractionResultHolder.success(itemstack);
    }
}
