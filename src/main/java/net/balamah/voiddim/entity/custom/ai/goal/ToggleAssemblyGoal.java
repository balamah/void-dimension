package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;

public class ToggleAssemblyGoal extends Goal {
	protected final Mob entity;

	public ToggleAssemblyGoal(Mob entity) {
		this.entity = entity;
	}

	@Override
	public boolean canUse() {
		return this.entity.getTarget() == null;
	}

	@Override
	public void start() {
		this.assemble(false);
	}

	@Override
	public void stop() {
		this.assemble(true);
	}

	@Override
	public void tick() {
		super.tick();

		if (this.entity.getTarget() == null) {
			this.entity.getNavigation().stop();
		}
	}

	protected void assemble(boolean hasTarget) {
		byte entityStatus;
		Level world = this.entity.level();

		entityStatus = (hasTarget) ? ModEntityStatuses.ASSEMBLE : ModEntityStatuses.DISASSEMBLE;

		this.entity.setPermanentlyInvulnerable(!hasTarget);

		if (!world.isClientSide()) {
			world.broadcastEntityEvent(this.entity, entityStatus);
		}
	}
}
