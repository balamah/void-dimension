package net.balamah.voiddim.entity.custom;

import org.jspecify.annotations.Nullable;

import net.balamah.voiddim.entity.custom.ai.goal.FollowEntityGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class CorruptedSheepEntity extends CorruptedHostileEntity {
	public CorruptedSheepEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.MAX_HEALTH, 30)
			.add(Attributes.FOLLOW_RANGE, 15)
			.add(Attributes.MOVEMENT_SPEED, 0.3F)
			.add(Attributes.ATTACK_DAMAGE, 15.0F)
			.add(Attributes.STEP_HEIGHT, 1.0);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.addGoal(
			1, new FollowEntityGoal(this, GloomShepherdEntity.class, 0.5, 2f, 16)
		);
	}

	@Override
	protected @Nullable SoundEvent getAmbientSound() {
		return ModSounds.CORRUPTED_SHEEP_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.CORRUPTED_SHEEP_AMBIENT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.CORRUPTED_SHEEP_AMBIENT;
	}
}
