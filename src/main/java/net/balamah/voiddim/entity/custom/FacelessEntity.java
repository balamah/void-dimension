package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.ScreamAttackGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.ScreamAttackUser;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

// TODO: Implement entity FacelessEntity
public class FacelessEntity extends CorruptedHostileEntity implements ScreamAttackUser {
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
	public final AnimationState sufferingAnimationState = new AnimationState();

	protected final int screamAttackCooldown = 260;
	protected int screamAttackTicks = 30;

	public FacelessEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 32)
			.add(Attributes.MOVEMENT_SPEED, 0.3F)
			.add(Attributes.ATTACK_DAMAGE, 9.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 35);
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.ROAR:
				this.sufferingAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.ROAR_STOP:
				this.sufferingAnimationState.stop();
				break;
			case ModEntityStatuses.ATTACK:
				this.attackAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.STOP_ATTACK:
				this.attackAnimationState.stop();
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	@Override
	public void tick() {
		super.tick();

		if (this.screamAttackTicks > 0) {
			this.screamAttackTicks--;
		}
	}

	@Override
	public int getScreamAttackCooldown() {
		return this.screamAttackCooldown;
	}

	@Override
	public int getScreamAttackTicks() {
		return this.screamAttackTicks;
	}

	@Override
	public void setScreamAttackTicks(int ticks) {
		this.screamAttackTicks = ticks;
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		// TODO: Change sound
		this.goalSelector.addGoal(
			1, new ScreamAttackGoal<>(this, 12, 10, SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM)
		);
	}
}
