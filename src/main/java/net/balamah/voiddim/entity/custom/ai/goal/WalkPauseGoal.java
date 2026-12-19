package net.balamah.voiddim.entity.custom.ai.goal;

import java.util.EnumSet;

import net.minecraft.world.entity.ai.goal.Goal;
import net.balamah.voiddim.interfaces.WalkAnimationUser;
import net.minecraft.world.entity.Mob;

public class WalkPauseGoal<T extends Mob & WalkAnimationUser> extends Goal {
	protected final T entity;
	protected int walkAnimationTicks;
	protected int walkPauseTicks;

	protected int walkingTicks;
	protected int lastTickCount;
	protected int pauseTicks;

	public WalkPauseGoal(T entity, int walkAnimationTicks, int walkPauseTicks) {
		this.setFlags(EnumSet.of(Goal.Flag.MOVE));

		this.entity = entity;
		this.walkAnimationTicks = walkAnimationTicks;
		this.walkPauseTicks = walkPauseTicks;
	}

	@Override
	public boolean canUse() {
		if (this.pauseTicks > 0) {
			return true;
		}

		int elapsedTicks = this.entity.tickCount - this.lastTickCount;
		this.lastTickCount = this.entity.tickCount;

		if (this.entity.getNavigation().isInProgress()) {
			this.walkingTicks += elapsedTicks;
		} else {
			this.walkingTicks = 0;
		}

		if (this.walkingTicks >= walkAnimationTicks) {
			this.walkingTicks = 0;
			this.pauseTicks = walkPauseTicks;
			return true;
		}

		return false;
	}

	@Override
	public boolean canContinueToUse() {
		return this.pauseTicks > 0;
	}

	@Override
	public void start() {
		this.entity.getNavigation().stop();
	}

	@Override
	public void tick() {
		this.entity.getNavigation().stop();
		this.entity.getWalkAnimationState().stop();

		this.lastTickCount = this.entity.tickCount;
		this.pauseTicks--;
	}
}
