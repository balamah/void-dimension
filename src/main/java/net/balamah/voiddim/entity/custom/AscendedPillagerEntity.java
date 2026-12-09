package net.balamah.voiddim.entity.custom;

import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.providers.VanillaEnchantmentProviders;
import net.minecraft.world.entity.monster.Monster;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class AscendedPillagerEntity extends Pillager {
	public AscendedPillagerEntity(EntityType<? extends Pillager> type, Level level) {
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
	public void performRangedAttack(final LivingEntity target, final float power) {
		this.performCrossbowAttack(this, 1.6F);
	}

	@Override
	protected void populateDefaultEquipmentSlots(
		final RandomSource random, final DifficultyInstance difficulty
	) {
		super.populateDefaultEquipmentSlots(random, difficulty);
		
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
}
