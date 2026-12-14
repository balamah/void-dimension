package net.balamah.voiddim.entity.custom.ai.goal.crutches;

import net.balamah.voiddim.entity.custom.ai.goal.base.SpellcastGoal;
import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;

public class BlindnessSpellGoal<T extends SpellcasterIllager & AscendedIllagerSpellcaster>
	extends SpellcastGoal<T>
{
	public BlindnessSpellGoal(T entity) {
		super(entity);
	}

	private int lastTargetId;

	@Override
	public boolean canUse() {
		if (!super.canUse()) {
			return false;
		} else if (this.entity.getTarget() == null) {
			return false;
		} else {
			return this.entity.getTarget().getId() == this.lastTargetId
				? false
				: getServerLevel(this.entity).getCurrentDifficultyAt(this.entity.blockPosition()).isHarderThan(Difficulty.NORMAL.ordinal());
		}
	}

	@Override
	public void start() {
		super.start();
		LivingEntity target = this.entity.getTarget();
		if (target != null) {
			this.lastTargetId = target.getId();
		}
	}

	@Override
	protected int getCastingTime() {
		return 20;
	}

	@Override
	protected int getCastingInterval() {
		return 180;
	}

	@Override
	protected void performSpellCasting() {
		this.entity.getTarget().addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 400), this.entity);
	}

	@Override
	protected SoundEvent getSpellPrepareSound() {
		return SoundEvents.ILLUSIONER_PREPARE_BLINDNESS;
	}

	@Override
	protected IllagerSpell getSpell() {
		return IllagerSpell.BLINDNESS;
	}
}
