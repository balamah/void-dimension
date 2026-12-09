package net.balamah.voiddim.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.Level;
import net.balamah.voiddim.entity.custom.AscendedPillagerEntity;

// TODO: Decrease damage
public class ModCrossbowItem extends CrossbowItem {
	protected final float shootingPower;
	private boolean startSoundPlayed = false;
	private boolean midLoadSoundPlayed = false;

	public ModCrossbowItem(Properties properties, float shootingPower) {
		super(properties);

		this.shootingPower = shootingPower;
	}

	@Override
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);
		ChargedProjectiles chargedProjectiles = itemStack.get(DataComponents.CHARGED_PROJECTILES);
		if (chargedProjectiles != null && !chargedProjectiles.isEmpty()) {
			this.performShooting(level, player, hand, itemStack, getShootingPower(chargedProjectiles), 1.0F, null);
			return InteractionResult.CONSUME;
		} else if (!player.getProjectile(itemStack).isEmpty()) {
			this.startSoundPlayed = false;
			this.midLoadSoundPlayed = false;
			player.startUsingItem(hand);
			return InteractionResult.CONSUME;
		} else {
			return InteractionResult.FAIL;
		}
	}

	protected float getShootingPower(final ChargedProjectiles projectiles) {
		return this.shootingPower;
	}

	@Override
	protected Projectile createProjectile(
		final Level level, final LivingEntity shooter, final ItemStack weapon,
		final ItemStack projectile, final boolean isCrit
	) {
		Projectile projectileEntity = super.createProjectile(
			level, shooter, weapon, projectile, isCrit
		);
		if (shooter instanceof AscendedPillagerEntity && projectileEntity instanceof AbstractArrow arrow) {
			arrow.setBaseDamage(
				shooter.getAttributeValue(Attributes.ATTACK_DAMAGE) / CrossbowItem.MOB_ARROW_POWER
			);
		}

		return projectileEntity;
	}
}
