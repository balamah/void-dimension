package net.balamah.voiddim.interfaces;

import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.minecraft.sounds.SoundEvent;

public interface AscendedIllagerSpellcaster {
	public void setSpellcastingTickCount(int ticks);
	public void getSpellcastingTickCount(int ticks);
	public SoundEvent getCastingSound();
	public void setSpell(IllagerSpell spell);
	public boolean isUsingSpell();
}
