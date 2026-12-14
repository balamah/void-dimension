package net.balamah.voiddim.entity.custom.ai.goal.crutches;

import net.balamah.voiddim.entity.custom.AscendedVexEntity;
import net.minecraft.world.entity.Targeting;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;

public class AscendedVexCopyOwnerTargetGoal extends TargetGoal {
	protected final AscendedVexEntity entity;

	private final TargetingConditions copyOwnerTargeting =
		TargetingConditions.forNonCombat().ignoreLineOfSight().ignoreInvisibilityTesting();

	public AscendedVexCopyOwnerTargetGoal(final AscendedVexEntity entity) {
		super(entity, false);

		this.entity = entity;
	}

	@Override
	public boolean canUse() {
		return this.entity.getOwner() instanceof Targeting owner && owner.getTarget() != null && this.canAttack(owner.getTarget(), this.copyOwnerTargeting);
	}

	@Override
	public void start() {
		this.entity.setTarget(this.entity.getOwner() instanceof Targeting owner ? owner.getTarget() : null);
		super.start();
	}
}
