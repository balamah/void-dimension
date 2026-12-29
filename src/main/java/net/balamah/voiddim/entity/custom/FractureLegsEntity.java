package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.custom.ai.goal.AttackNearEntityGoal;
import net.balamah.voiddim.entity.custom.ai.goal.FollowEntityGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class FractureLegsEntity extends CorruptedHostileEntity {
	public FractureLegsEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 25)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.ATTACK_DAMAGE, 6.7f)
			.add(Attributes.FOLLOW_RANGE, 35)
			.add(Attributes.MOVEMENT_SPEED, 0.36F);
	}

	@Override
	public void tick() {
		super.tick();

		Vec3 position = new Vec3(this.getX(), this.getY(), this.getZ());
		if (!GettersHelper.isEntityNearby(this.level(), position, 25, FractureEntity.class)) {
			this.getNavigation().stop();
		}
	}

	@Override
	protected void initAttackGoals() {
		this.goalSelector.addGoal(
			1, new AttackNearEntityGoal<FractureEntity>(
				this, 1.0, false, 25, FractureEntity.class
			)
		);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.addGoal(
			3, new FollowEntityGoal(this, FractureEntity.class, 1, 4f, 16)
		);
	}
}
