package net.balamah.voiddim.entity.custom.ai.goal;

import net.minecraft.world.entity.PathfinderMob;

import java.util.List;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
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
		return this.isEntityNearby();
	}
	
	protected boolean isEntityNearby() {
		Vec3 position = new Vec3(this.entity.getX(), this.entity.getY(), this.entity.getZ());
		AABB box = new AABB(
			position.x - this.radius, position.y - this.radius, position.z - this.radius,
			position.x + this.radius, position.y + this.radius, position.z + this.radius
		);

		List<T> entities = this.entity.level().getEntitiesOfClass(
			this.entityCrushClass, box, entity -> entity.isAlive()
		);

		return !entities.isEmpty();
	}
}
