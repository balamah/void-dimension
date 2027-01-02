package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.ModNearestEntityTargetGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;

// TODO: Implement entity DopplerEntity
public class DopplerEntity extends CorruptedHostileEntity {
    public final AnimationState transformingAnimationState = new AnimationState();

	public DopplerEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 15)
			.add(Attributes.MOVEMENT_SPEED, 0.2F)
			.add(Attributes.ATTACK_DAMAGE, 5.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 25);
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.TRANSFORM:
				this.transformingAnimationState.start(this.tickCount);
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	@Override
	protected void initTargets() {
		this.targetSelector.addGoal(
			2, new ModNearestEntityTargetGoal<AgeableMob>(this, 32, AgeableMob.class)
		);
	}

	// TODO: Add goal TransformGoal
	@Override
	protected void registerGoals() {
		super.registerGoals();
		
		this.goalSelector.addGoal(
			1, new AvoidEntityGoal<>(this, Player.class, 8.0F, 1.2, 1.6)
		);
	}
}
