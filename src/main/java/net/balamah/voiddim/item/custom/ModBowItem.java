package net.balamah.voiddim.item.custom;

import org.jspecify.annotations.Nullable;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;

public class ModBowItem extends BowItem {
	protected final double bowDamage;

	public ModBowItem(Properties properties, double arrowDamage) {
		super(properties);

		this.bowDamage = arrowDamage;
	}

	@Override
	protected void shootProjectile(
		LivingEntity shooter, Projectile projectileEntity, int index, float power,
		float uncertainty, float angle, @Nullable LivingEntity targetOverrride
	) {
		this.prepareProjectile(projectileEntity);

		super.shootProjectile(
			shooter, projectileEntity, index, power, uncertainty, angle, targetOverrride
		);
	}

	public void prepareProjectile(Projectile projectileEntity) {
		if (projectileEntity instanceof AbstractArrow arrow) {
			arrow.setBaseDamage(this.bowDamage);
		}
	}
	
}
