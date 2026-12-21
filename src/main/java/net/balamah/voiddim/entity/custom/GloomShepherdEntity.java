package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.ModEntities;
import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.SummonGroupEntitiesGoal;
import net.balamah.voiddim.entity.custom.ai.goal.WalkPauseGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.WalkAnimationUser;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;

// TODO: Implement entity GloomShepherdEntity
public class GloomShepherdEntity extends CorruptedHostileEntity implements WalkAnimationUser {
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState summonAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();

	public GloomShepherdEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 32)
			.add(Attributes.MOVEMENT_SPEED, 0.26F)
			.add(Attributes.ATTACK_DAMAGE, 12.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 50);
	}

	@Override
	public void tick() {
		super.tick();

		if (this.walkAnimation.isMoving()) {
			this.walkAnimationState.startIfStopped(this.tickCount);
		} else {
			this.walkAnimationState.stop();
		}
	}

	@Override
	public AnimationState getWalkAnimationState() {
		return this.walkAnimationState;
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.ATTACK:
				this.attackAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.STOP_ATTACK:
				this.attackAnimationState.stop();
				break;
			case ModEntityStatuses.SUMMON_ENTITIES_START:
				this.summonAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.SUMMON_ENTITIES_FINISH:
				this.summonAnimationState.stop();
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		/*
		 * TODO: Change goal init
		 * - Change sound SoundEvents.AMETHYST_BLOCK_CHIME
		 */
		Goal spawnEntitiesGoal = new SummonGroupEntitiesGoal<GloomShepherdEntity, CorruptedSheepEntity>(
			this, CorruptedSheepEntity.class, ModEntities.CORRUPTED_SHEEP,
			1, 2, 19, 5, ModSounds.GHOST_ATTACKED
		);

		this.goalSelector.addGoal(0, new WalkPauseGoal<>(this, 26, 3));

		this.goalSelector.addGoal(2, spawnEntitiesGoal);
	}
}
