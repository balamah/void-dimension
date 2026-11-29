package net.balamah.voiddim.entity.custom.ai.goal;

import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.resources.Identifier;

public class SlowedRandomStrollGoal extends WaterAvoidingRandomStrollGoal {
	protected final int movingBackwardsTickCount;

	protected int tick;

	protected final Identifier attributeId = Identifier.withDefaultNamespace("speed");
	protected final AttributeModifier attributeModifier =
		new AttributeModifier(
			this.attributeId, -2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE
		);

	protected final AttributeInstance entityAttributeInstance;

	public SlowedRandomStrollGoal(
		PathfinderMob mob, double speedModifier, int movingBackwardsTickCount
	) {
		super(mob, speedModifier);

		this.movingBackwardsTickCount = movingBackwardsTickCount;
		this.entityAttributeInstance = this.mob.getAttribute(Attributes.MOVEMENT_SPEED);
	}

	@Override
	public void start() {
		super.start();

		if (!this.entityAttributeInstance.hasModifier(attributeId)) {
			this.entityAttributeInstance.addTransientModifier(this.attributeModifier);
		}
	}

	@Override
	public void stop() {
		super.stop();

		this.tick = 0;
		this.removeSpeedModifier();
	}

	@Override
	public void tick() {
		super.tick();

		this.tick++;

		if (this.tick >= this.movingBackwardsTickCount) {
			this.removeSpeedModifier();
		}
	}

	protected void removeSpeedModifier() {
		this.entityAttributeInstance.removeModifier(this.attributeModifier);
	}
}
