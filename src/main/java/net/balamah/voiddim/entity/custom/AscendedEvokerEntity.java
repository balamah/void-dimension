package net.balamah.voiddim.entity.custom;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.balamah.voiddim.entity.custom.ai.goal.AscendedVexSpawnGoal;
import net.balamah.voiddim.entity.custom.ai.goal.AttackSpellGoal;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.raid.Raid;
import org.jspecify.annotations.Nullable;

public class AscendedEvokerEntity extends Evoker implements AscendedIllagerSpellcaster {
	protected int customSpellCastingTickCount = 0;

	/*
	 * My sanity is running low.
	 * Why does using IllagerSpell results in using SpellcasterIllager.IllagerSpell,
	 * which is private? I don't understand now, moreover i got
	 * problems to solve in life
	 */
	@SuppressWarnings("unused")
	private net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell currentSpell =
		net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell.NONE;

	private static final EntityDataAccessor<Byte> DATA_SPELL_CASTING_ID =
		SynchedEntityData.defineId(AscendedEvokerEntity.class, EntityDataSerializers.BYTE);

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
	protected void populateDefaultEquipmentSlots(
		final RandomSource random, final DifficultyInstance difficulty
	) {
		this.setItemSlot(
			EquipmentSlot.HEAD,
			Raid.getOminousBannerInstance(
				this.registryAccess().lookupOrThrow(Registries.BANNER_PATTERN)
			)
		);
	}

	@Override
	public SpawnGroupData finalizeSpawn(
		ServerLevelAccessor level, DifficultyInstance difficulty,
		EntitySpawnReason spawnReason, @Nullable SpawnGroupData groupData
	) {
		groupData = super.finalizeSpawn(level, difficulty, spawnReason, groupData);
		this.populateDefaultEquipmentSlots(level.getRandom(), difficulty);

		return groupData;
	}

	@Override
	public void setSpellcastingTickCount(int ticks) {
		this.customSpellCastingTickCount = ticks;
	}

	@Override
	public int getSpellcastingTickCount(int ticks) {
		return this.customSpellCastingTickCount;
	}

	@Override
	public SoundEvent getCastingSound() {
		return ModSounds.ASCENDED_ILLAGER_LAUGH;
	}

	@Override
	public void setSpell(net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell spell) {
		this.currentSpell = spell;
		this.entityData.set(DATA_SPELL_CASTING_ID, (byte)spell.id);
	}

	@Override
	public boolean isUsingSpell() {
		return (this.level().isClientSide()) ?
			this.entityData.get(DATA_SPELL_CASTING_ID) > 0 :
			this.customSpellCastingTickCount > 0;
	}

	@Override
	public IllagerArmPose getArmPose() {
		if (this.isUsingSpell()) {
			return AbstractIllager.IllagerArmPose.SPELLCASTING;
		}

		return super.getArmPose();
	}

	@Override
	protected void defineSynchedData(Builder entityData) {
		super.defineSynchedData(entityData);

		entityData.define(DATA_SPELL_CASTING_ID, (byte)0);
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
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);
		
		if (this.customSpellCastingTickCount > 0) {
			if (--this.customSpellCastingTickCount == 0) {
				this.setSpell(net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell.NONE);
			}
		}
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(4, new AscendedVexSpawnGoal<>(this));
		this.goalSelector.addGoal(5, new AttackSpellGoal<>(this));
		this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 8.0F, 0.6, 1.0));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
		this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
		this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this, Raider.class).setAlertOthers());
		this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true).setUnseenMemoryTicks(300));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, AgeableMob.class, true).setUnseenMemoryTicks(300));
	}
}
