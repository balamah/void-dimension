package net.balamah.voiddim.entity.custom.ai.goal;

import java.util.List;

import net.balamah.voiddim.custom.helpers.*;
import net.balamah.voiddim.effect.ModDamageSources;
import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.base.SlowMovementGoal;
import net.balamah.voiddim.entity.custom.base.BossEntity;
import net.balamah.voiddim.entity.custom.base.ModHostileEntity;
import net.balamah.voiddim.interfaces.ScreamAttackUser;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public class WindChangingScreamAttackGoal<T extends ModHostileEntity & ScreamAttackUser>
	extends SlowMovementGoal<T>
{
	protected final int attackRadius;
	protected final int screamAttackTick;
	protected final SoundEvent screamSound;

	public WindChangingScreamAttackGoal(
		T entity, int attackRadius, int screamAttackTick, SoundEvent screamSound
	) {
		super(entity);

		this.attackRadius = attackRadius;
		this.screamAttackTick = screamAttackTick;
		this.screamSound = screamSound;
	}

	@Override
	public boolean canUse() {
		return this.entity.getTarget() != null && this.entity.getScreamAttackTicks() == 0;
	}

	@Override
	public void start() {
		super.start();

		this.sendEntityStatus(ModEntityStatuses.ROAR);
		this.addSpeedModifier();
	}

	@Override
	public void stop() {
		super.stop();

		this.sendEntityStatus(ModEntityStatuses.ROAR_STOP);
		this.entity.setScreamAttackTicks(this.entity.getScreamAttackCooldown());
		this.removeSpeedModifier();
	}

	@Override
	public void tick() {
		super.tick();

		if (this.tick == this.screamAttackTick) {
			this.entity.playSound(this.screamSound);
			this.controlWind();
			this.performScreamAttack();
			this.stop();
		}
	}

	protected void performScreamAttack() {
		if (!(this.entity.level() instanceof ServerLevel serverLevel)) {
			return;
		}

		List<LivingEntity> entities = entity.level().getEntitiesOfClass(
			LivingEntity.class,
			entity.getBoundingBox().inflate(this.attackRadius),
			e -> !e.isSpectator()
		);
		
		for (LivingEntity victim : entities) {
			if (this.shouldIgnoreVictim(victim)) {
				continue;
			}

			victim.hurtServer(serverLevel, ModDamageSources.scream(serverLevel), 9f);
			victim.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 400, 0));
		}
	}

	protected boolean shouldIgnoreVictim(LivingEntity victim) {
		return victim instanceof BossEntity ||
				victim == this.entity ||
				!ConditionsHelper.isTargetVisible(entity, victim) ||
				victim.isBlocking();
	}

	// TODO: Change direction of the wind
	protected void controlWind() {
		
	}
}
