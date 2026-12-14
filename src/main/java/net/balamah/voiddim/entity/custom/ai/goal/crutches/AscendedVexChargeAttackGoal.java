package net.balamah.voiddim.entity.custom.ai.goal.crutches;

import java.util.EnumSet;

import net.balamah.voiddim.entity.custom.AscendedVexEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

public class AscendedVexChargeAttackGoal extends Goal {
	protected final AscendedVexEntity entity;

	public AscendedVexChargeAttackGoal(AscendedVexEntity entity) {
		this.setFlags(EnumSet.of(Goal.Flag.MOVE));
		this.entity = entity;
	}

	@Override
	public boolean canUse() {
		LivingEntity target = this.entity.getTarget();
		return target != null && target.isAlive() && !this.entity.getMoveControl().hasWanted() && this.entity.getRandom().nextInt(reducedTickDelay(7)) == 0
			? this.entity.distanceToSqr(target) > 4.0
			: false;
	}

	@Override
	public boolean canContinueToUse() {
		return this.entity.getMoveControl().hasWanted() && this.entity.isCharging() && this.entity.getTarget() != null && this.entity.getTarget().isAlive();
	}

	@Override
	public void start() {
		LivingEntity attackTarget = this.entity.getTarget();
		if (attackTarget != null) {
			Vec3 eyePosition = attackTarget.getEyePosition();
			this.entity.getMoveControl().setWantedPosition(eyePosition.x, eyePosition.y, eyePosition.z, 1.0);
		}

		this.entity.setIsCharging(true);
		this.entity.playSound(SoundEvents.VEX_CHARGE, 1.0F, 1.0F);
	}

	@Override
	public void stop() {
		this.entity.setIsCharging(false);
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}

	@Override
	public void tick() {
		LivingEntity attackTarget = this.entity.getTarget();
		if (attackTarget != null) {
			if (this.entity.getBoundingBox().intersects(attackTarget.getBoundingBox())) {
				this.entity.doHurtTarget(getServerLevel(this.entity.level()), attackTarget);
				this.entity.setIsCharging(false);
			} else {
				double distance = this.entity.distanceToSqr(attackTarget);
				if (distance < 9.0) {
					Vec3 eyePosition = attackTarget.getEyePosition();
					this.entity.getMoveControl().setWantedPosition(eyePosition.x, eyePosition.y, eyePosition.z, 1.0);
				}
			}
		}
	}
}
