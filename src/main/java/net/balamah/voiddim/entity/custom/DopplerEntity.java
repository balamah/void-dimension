package net.balamah.voiddim.entity.custom;

import org.jspecify.annotations.Nullable;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.ModConstants;
import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.ModNearestEntityTargetGoal;
import net.balamah.voiddim.entity.custom.ai.goal.TransformGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.TransformUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;

// TODO: Implement entity DopplerEntity
public class DopplerEntity extends CorruptedHostileEntity implements TransformUser {
	public final AnimationState transformingAnimationState = new AnimationState();

	protected final int transformCooldown = 300;
	protected int transformTicks;
	protected boolean isDisguised;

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
	public boolean isInvisible() {
		return this.isDisguised || super.isInvisible();
	}

	@Override
	public void tick() {
		if (this.isDisguised()) {
			this.setDeltaMovement(Vec3.ZERO);
			this.getNavigation().stop();
		}

		super.tick();
	}

	@Override
	public void setTarget(@Nullable LivingEntity target) {
		if (this.isDisguised()) {
			VoidDimension.LOGGER.info(
				"The doppler had been transformed and is disguised, therefore it can't change the target"
			);
			
			return;
		}
		
		super.setTarget(target);
	}

	@Override
	public int getTransformCooldown() {
		return this.transformCooldown;
	}

	@Override
	public int getTransformTicks() {
		return this.transformTicks;
	}

	@Override
	public void setTransformTicks(int ticks) {
		this.transformTicks = ticks;
	}

	@Override
	public boolean isDisguised() {
		return this.isDisguised;
	}

	@Override
	public void setDisguised(boolean isDormant) {
		this.isDisguised = isDormant;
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

		this.goalSelector.addGoal(
			2, new TransformGoal<DopplerEntity>(
				this, 15, 25, 25, SoundEvents.AMETHYST_BLOCK_BREAK,
				ModConstants.dopplerTransformationOptions
			)
		);
	}
}
