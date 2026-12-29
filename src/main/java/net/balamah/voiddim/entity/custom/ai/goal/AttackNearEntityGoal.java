package net.balamah.voiddim.entity.custom.ai.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class AttackNearEntityGoal<T extends Entity> extends VoidHostileEntityAttackGoal {
	protected final double radius;
	protected final Class<T> entityCrushClass;

	public AttackNearEntityGoal(
		PathfinderMob entity, double speed, boolean pauseWhenMobIdle,
		double radius, Class<T> entityCrushClass
	) {
		super(entity, speed, pauseWhenMobIdle);
		
		this.radius = radius;
		this.entityCrushClass = entityCrushClass;
	}

	@Override
	public boolean canUse() {
		Level world = this.entity.level();
		Vec3 position = new Vec3(this.entity.getX(), this.entity.getY(), this.entity.getZ());

		return GettersHelper.isEntityNearby(world, position, this.radius, this.entityCrushClass);
	}
}
