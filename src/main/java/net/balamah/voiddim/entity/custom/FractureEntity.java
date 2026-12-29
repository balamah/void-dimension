package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.ToggleAssemblyGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.balamah.voiddim.sound.ModSounds;

// TODO: Implement FractureEntity entity
public class FractureEntity extends CorruptedHostileEntity {
	public final AnimationState idleAnimationState = new AnimationState();
	public final AnimationState disassembleAnimationState = new AnimationState();
	public final AnimationState assembleAnimationState = new AnimationState();

    protected int idleAnimationTimeout = 0;
	
	public FractureEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 35)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.ATTACK_DAMAGE, 7.6f)
			.add(Attributes.FOLLOW_RANGE, 35)
			.add(Attributes.MOVEMENT_SPEED, 0.36F);
	}

	@Override
	public void tick() {
		super.tick();

		if (this.hasTarget()) {
			this.getLookControl().setLookAt(this.getTarget(), 30.0F, 30.0F);
		}

		if (this.level().isClientSide() && this.hasTarget()) {
			this.setupAnimationStates();
		}

		if (!this.level().isClientSide() && !this.hasTarget()) {
			this.setYRot(this.yRotO);
			this.setXRot(this.xRotO);
			this.setYHeadRot(this.yHeadRotO);
			this.setYBodyRot(this.yBodyRotO);
		}
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.ASSEMBLE:
				this.disassembleAnimationState.stop();
				this.assembleAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.DISASSEMBLE:
				this.assembleAnimationState.stop();
				this.disassembleAnimationState.start(this.tickCount);
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	@Override
	public float rotate(Rotation rotation) {
		if (this.hasTarget()) {
			super.rotate(rotation);
		}

		return 0;
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.addGoal(2, new ToggleAssemblyGoal(this));
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.SHATTERED_SENTINEL_DEATH;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.SHATTERED_SENTINEL_HIT;
	}

	protected void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }
}
