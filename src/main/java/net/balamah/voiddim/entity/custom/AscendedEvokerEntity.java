package net.balamah.voiddim.entity.custom;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.balamah.voiddim.entity.custom.ai.goal.AscendedVexSpawnGoal;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;

public class AscendedEvokerEntity extends Evoker implements AscendedIllagerSpellcaster  {
	public AscendedEvokerEntity(EntityType<? extends Evoker> type, Level level) {
		super(type, level);
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.MOVEMENT_SPEED, 0.40F)
			.add(Attributes.FOLLOW_RANGE, 25.0)
			.add(Attributes.MAX_HEALTH, 35.0)
			.add(Attributes.ATTACK_DAMAGE, 10.0);
	}

	@Override
	public boolean isCaptain() {
		return true;
	}

	@Override
	public int getAmbientSoundInterval() {
		return (this.getTarget() == null) ? 80 : 40;
	}

	@Override
	public float getVoicePitch() {
		return 1f;
	}

	@Override
	public void setSpellcastingTickCount(int ticks) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setSpellcastingTickCount'");
	}

	@Override
	public void getSpellcastingTickCount(int ticks) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getSpellcastingTickCount'");
	}

	@Override
	public SoundEvent getCastingSound() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getCastingSound'");
	}

	public void setSpell(IllagerSpell spell) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setSpell'");
	}

	@Override
	public boolean isUsingSpell() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'isUsingSpell'");
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return (this.getTarget() == null) ?
			ModSounds.ASCENDED_ILLAGER_AMBIENT : ModSounds.ASCENDED_ILLAGER_LAUGH;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.ASCENDED_ILLAGER_DAMAGE;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.ASCENDED_ILLAGER_DEATH;
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new Evoker.EvokerCastingSpellGoal());
		this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, 8.0F, 0.6, 1.0));
		this.goalSelector.addGoal(4, new AscendedVexSpawnGoal<>(this));
		this.goalSelector.addGoal(5, new Evoker.EvokerAttackSpellGoal());
		this.goalSelector.addGoal(6, new Evoker.EvokerWololoSpellGoal());
		this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
		this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this, Raider.class).setAlertOthers());
		this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true).setUnseenMemoryTicks(300));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AgeableMob.class, false));
	}
}
