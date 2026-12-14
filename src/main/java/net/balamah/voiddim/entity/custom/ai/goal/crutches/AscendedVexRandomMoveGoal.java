package net.balamah.voiddim.entity.custom.ai.goal.crutches;

import java.util.EnumSet;

import net.balamah.voiddim.entity.custom.AscendedVexEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;

public class AscendedVexRandomMoveGoal extends Goal {
	protected final AscendedVexEntity entity;

	public AscendedVexRandomMoveGoal(AscendedVexEntity entity) {
		this.setFlags(EnumSet.of(Goal.Flag.MOVE));

		this.entity = entity;
	}

	@Override
	public boolean canUse() {
		return !this.entity.getMoveControl().hasWanted() && this.entity.getRandom().nextInt(reducedTickDelay(7)) == 0;
	}

	@Override
	public boolean canContinueToUse() {
		return false;
	}

	@Override
	public void tick() {
		BlockPos boundOrigin = this.entity.getBoundOrigin();
		if (boundOrigin == null) {
			boundOrigin = this.entity.blockPosition();
		}

		for (int attempts = 0; attempts < 3; attempts++) {
			BlockPos testPos = boundOrigin.offset(this.entity.getRandom().nextInt(15) - 7, this.entity.getRandom().nextInt(11) - 5, this.entity.getRandom().nextInt(15) - 7);
			if (this.entity.level().isEmptyBlock(testPos)) {
				this.entity.getMoveControl().setWantedPosition(testPos.getX() + 0.5, testPos.getY() + 0.5, testPos.getZ() + 0.5, 0.25);
				if (this.entity.getTarget() == null) {
					this.entity.getLookControl().setLookAt(testPos.getX() + 0.5, testPos.getY() + 0.5, testPos.getZ() + 0.5, 180.0F, 20.0F);
				}
				break;
			}
		}
	}
}
