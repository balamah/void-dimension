package net.balamah.voiddim.effect.custom;

import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enderman;

import java.util.Arrays;

import net.balamah.voiddim.custom.helpers.*;
import net.balamah.voiddim.effect.ModDamageSources;
import net.balamah.voiddim.effect.ModEffects;

public class CorruptionEffect extends MobEffect {
	public CorruptionEffect() {
		super(MobEffectCategory.HARMFUL, 0xFF444444);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(
		ServerLevel world, LivingEntity entity, int amplifier
	) {
		// Kill enderman immediately to convert him into corrupted stalker
		if (entity instanceof Enderman) {
			amplifier *= 20;
		}

		if (!(entity instanceof CorruptedHostileEntity) &&
			!entity.hasEffect(ModEffects.DIVINE_PROTECTION) &&
			!Arrays.asList(ModConstants.corruptionImmuneEntities).contains(entity.getType()) &&
			!ModConstants.entityCorruptionAscensionMap.containsKey(entity.getType())
		) {
			DamageSource damageSource = ModDamageSources.corruption(world);
			entity.hurtServer(world, damageSource, 8.0f * (amplifier + 1));
		}

		return super.applyEffectTick(world, entity, amplifier);
	}
}
