package net.balamah.voiddim.entity.custom;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.illager.Illusioner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.balamah.voiddim.entity.custom.ai.goal.crutches.MirrorSpellGoal;

import org.jspecify.annotations.Nullable;

import net.balamah.voiddim.entity.custom.ai.goal.ImprovedRangedBowAttackGoal;
import net.balamah.voiddim.entity.custom.ai.goal.crutches.BlindnessSpellGoal;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.balamah.voiddim.item.ModItems;
import net.balamah.voiddim.item.custom.ModBowItem;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.raid.Raid;

public class AscendedIllusionerEntity extends Illusioner implements AscendedIllagerSpellcaster {
	protected int customSpellCastingTickCount = 0;

	/*
	 * My sanity is running low.
	 * Why does using IllagerSpell results in using SpellcasterIllager.IllagerSpell,
	 * which is private? I don't understand now, moreover i got problems to solve in life.
	 *
	 * UPDATE: The problems i have solved, and but i still don't understand type confusion
	 */
	@SuppressWarnings("unused")
	private net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell currentSpell =
		net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell.NONE;

	private static final EntityDataAccessor<Byte> DATA_SPELL_CASTING_ID =
		SynchedEntityData.defineId(AscendedIllusionerEntity.class, EntityDataSerializers.BYTE);

	public AscendedIllusionerEntity(EntityType<? extends Illusioner> type, Level level) {
		super(type, level);
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.MOVEMENT_SPEED, 0.5)
			.add(Attributes.FOLLOW_RANGE, 18.0)
			.add(Attributes.MAX_HEALTH, 40.0);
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
	public void performRangedAttack(LivingEntity target, float power) {
		ItemStack bowItem = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, ModItems.OBSIDIAN_BOW));
		ItemStack projectile = this.getProjectile(bowItem);
		AbstractArrow arrow = ProjectileUtil.getMobArrow(this, projectile, power, bowItem);
		if (bowItem.getItem() instanceof ModBowItem bow) {
			bow.prepareProjectile(arrow, 1.75);
		}

		double xd = target.getX() - this.getX();
		double yd = target.getY(0.3333333333333333) - arrow.getY();
		double zd = target.getZ() - this.getZ();
		double distanceToTarget = Math.sqrt(xd * xd + zd * zd);
		if (this.level() instanceof ServerLevel serverLevel) {
			Projectile.spawnProjectileUsingShoot(
				arrow, serverLevel, projectile, xd,
				yd + distanceToTarget * 0.2F,
				zd, 1.6F, this.rangedAttackUncertainty(serverLevel)
			);
		}

		this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
	}

	@Override
	public SpawnGroupData finalizeSpawn(
		ServerLevelAccessor level, DifficultyInstance difficulty,
		EntitySpawnReason spawnReason, @Nullable SpawnGroupData groupData
	) {
		groupData = super.finalizeSpawn(level, difficulty, spawnReason, groupData);

		this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.OBSIDIAN_BOW));
		this.populateDefaultEquipmentSlots(level.getRandom(), difficulty);
		
		return groupData;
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
		this.goalSelector.addGoal(4, new MirrorSpellGoal<>(this));
		this.goalSelector.addGoal(5, new BlindnessSpellGoal<>(this));
		this.goalSelector.addGoal(
			6, new ImprovedRangedBowAttackGoal<AscendedIllusionerEntity>(
				this, 0.5, 20, 15.0F, ModItems.OBSIDIAN_BOW
			)
		);
		this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
		this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this, Raider.class).setAlertOthers());
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true).setUnseenMemoryTicks(300));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AgeableMob.class, false).setUnseenMemoryTicks(300));
	}
}
