package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.custom.ai.goal.CrossbowAttackGoal;
import net.balamah.voiddim.item.ModItems;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

public class AscendedPillagerEntity extends Pillager {
	public AscendedPillagerEntity(EntityType<? extends Pillager> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.MOVEMENT_SPEED, 0.40F)
			.add(Attributes.FOLLOW_RANGE, 25.0)
			.add(Attributes.MAX_HEALTH, 35.0)
			.add(Attributes.ATTACK_DAMAGE, 14.0);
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
	public void performRangedAttack(final LivingEntity target, final float power) {
		InteractionHand hand = ProjectileUtil.getWeaponHoldingHand(
			this, ModItems.OBSIDIAN_CROSSBOW
		);
		ItemStack crossbowStack = this.getItemInHand(hand);
		if (crossbowStack.getItem() instanceof CrossbowItem crossbow) {
			crossbow.performShooting(
				this.level(), this, hand, crossbowStack, 1.6F,
				this.rangedAttackUncertainty(this.level()), target
			);
		}

		this.onCrossbowAttackPerformed();
	}

	@Override
	public IllagerArmPose getArmPose() {
		if (this.isChargingCrossbow()) {
			return IllagerArmPose.CROSSBOW_CHARGE;
		} else if (this.isHolding(ModItems.OBSIDIAN_CROSSBOW)) {
			return IllagerArmPose.CROSSBOW_HOLD;
		} else {
			return this.isAggressive() ? IllagerArmPose.ATTACKING : IllagerArmPose.NEUTRAL;
		}
	}

	@Override
	public boolean canUseNonMeleeWeapon(ItemStack item) {
		return item.getItem() == ModItems.OBSIDIAN_CROSSBOW;
	}

	@Override
	protected void populateDefaultEquipmentSlots(
		final RandomSource random, final DifficultyInstance difficulty
	) {
		this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.OBSIDIAN_CROSSBOW));
		
		this.setItemSlot(
			EquipmentSlot.HEAD,
			Raid.getOminousBannerInstance(
				this.registryAccess().lookupOrThrow(Registries.BANNER_PATTERN)
			)
		);

		this.enchantCrossbow();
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

	protected void enchantCrossbow() {
		ItemStack crossbow = this.getItemBySlot(EquipmentSlot.MAINHAND);
		HolderGetter<Enchantment> enchantments =
			this.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);

		EnchantmentHelper.updateEnchantments(crossbow, builder -> {
			builder.set(enchantments.getOrThrow(Enchantments.MULTISHOT), 1);
			builder.set(enchantments.getOrThrow(Enchantments.PIERCING), 10);
			builder.set(enchantments.getOrThrow(Enchantments.QUICK_CHARGE), 3);
		});
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(2, new Raider.HoldGroundAttackGoal(this, 10.0F));
		this.goalSelector.addGoal(
			3, new CrossbowAttackGoal<>(this, 1.0, 8.0F, ModItems.OBSIDIAN_CROSSBOW)
		);
		this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 15.0F, 1.0F));
		this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 15.0F));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this, Raider.class).setAlertOthers());
		this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AgeableMob.class, false));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
	}
}
