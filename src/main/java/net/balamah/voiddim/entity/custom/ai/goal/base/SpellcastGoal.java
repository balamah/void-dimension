package net.balamah.voiddim.entity.custom.ai.goal.base;

import org.jetbrains.annotations.Nullable;

import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;

/*
 * Freaking mojang's code.
 * They made EvokerSummonSpellGoal and SpellcasterIllager.SpellcasterUseSpellGoal
 * private subclasses, which makes it impossible to override entity's functionality easily.
 * Moreover those subclasses use restricted methods and attributes
 *
 * Therefore i copied their code here.
 * If you are a mojang's employee, please create a task to refactor the code,
 * you don't know how painful is it to modify your entities.
 *
 * The reason for custom spell methods is SpellcasterIllager.IllagerSpell,
 * which can't be used outside of the entity that extends SpellcasterIllager
 */
public abstract class SpellcastGoal<T extends SpellcasterIllager & AscendedIllagerSpellcaster>
	extends Goal
{
	protected final T entity;
	protected int attackWarmupDelay;
	protected int nextAttackTickCount;

	public SpellcastGoal(T entity) {
		this.entity = entity;
	}

	@Override
	public boolean canUse() {
		LivingEntity target = this.entity.getTarget();
		if (target == null || !target.isAlive()) {
			return false;
		} else {
			return this.entity.isCastingSpell() ? false : this.entity.tickCount >= this.nextAttackTickCount;
		}
	}

	@Override
	public boolean canContinueToUse() {
		LivingEntity target = this.entity.getTarget();
		return target != null && target.isAlive() && this.attackWarmupDelay > 0;
	}

	@Override
	public void start() {
		this.attackWarmupDelay = this.adjustedTickDelay(this.getCastWarmupTime());
		this.entity.setSpellcastingTickCount(this.getCastingTime());
		this.nextAttackTickCount = this.entity.tickCount + this.getCastingInterval();
		SoundEvent spellPrepareSound = this.getSpellPrepareSound();
		if (spellPrepareSound != null) {
			this.entity.playSound(spellPrepareSound, 1.0F, 1.0F);
		}

		this.entity.setSpell(this.getSpell());
	}

	@Override
	public void tick() {
		this.attackWarmupDelay--;
		if (this.attackWarmupDelay == 0) {
			this.performSpellCasting();
			this.entity.playSound(this.entity.getCastingSound(), 1.0F, 1.0F);
		}
	}

	protected int getCastWarmupTime() {
		return 20;
	}

	protected abstract void performSpellCasting();
	protected abstract int getCastingTime();
	protected abstract int getCastingInterval();
	protected abstract @Nullable SoundEvent getSpellPrepareSound();
	protected abstract IllagerSpell getSpell();
}
