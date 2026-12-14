package net.balamah.voiddim.entity.custom.ai.goal.crutches;

import org.jetbrains.annotations.Nullable;

import net.balamah.voiddim.entity.custom.ai.goal.base.SpellcastGoal;
import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;

public class MirrorSpellGoal<T extends SpellcasterIllager & AscendedIllagerSpellcaster>
	extends SpellcastGoal<T>
{
	public MirrorSpellGoal(T entity) {
		super(entity);
	}

	@Override
	public boolean canUse() {
		return !super.canUse() ? false : !this.entity.hasEffect(MobEffects.INVISIBILITY);
	}

	@Override
	protected int getCastingTime() {
		return 20;
	}

	@Override
	protected int getCastingInterval() {
		return 340;
	}

	@Override
	protected void performSpellCasting() {
		this.entity.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 1200));
	}

	@Override
	protected @Nullable SoundEvent getSpellPrepareSound() {
		return SoundEvents.ILLUSIONER_PREPARE_MIRROR;
	}

	@Override
	protected IllagerSpell getSpell() {
		return IllagerSpell.DISAPPEAR;
	}
}
