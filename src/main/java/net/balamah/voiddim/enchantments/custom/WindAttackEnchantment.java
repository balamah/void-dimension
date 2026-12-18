package net.balamah.voiddim.enchantments.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.balamah.voiddim.custom.WindService;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

public record WindAttackEnchantment(LevelBasedValue amount) implements EnchantmentEntityEffect {
	public static final MapCodec<WindAttackEnchantment> CODEC = RecordCodecBuilder.mapCodec(instance ->
		instance.group(
				LevelBasedValue.CODEC.fieldOf("amount").forGetter(WindAttackEnchantment::amount)
		).apply(instance, WindAttackEnchantment::new)
	);

	@Override
	public void apply(
		ServerLevel serverLevel, int level, EnchantedItemInUse context,
		Entity target, Vec3 pos
	) {
		if (target instanceof LivingEntity victim) {
			if (context.owner() != null && context.owner() instanceof Player) {
				Vec3 direction = WindService.getWindDirection();
				float speed = (WindService.getWindSpeed() + level) * 0.5f;

				target.push(direction.scale(speed));
				serverLevel.sendParticles(
					ParticleTypes.GUST,
					target.getX(),
					target.getY(),
					target.getZ(),
					10,
					1.0, 1.0, 1.0,
					0.1);
			}
		}
	}

	@Override
	public MapCodec<? extends EnchantmentEntityEffect> codec() {
		return CODEC;
	}
}
