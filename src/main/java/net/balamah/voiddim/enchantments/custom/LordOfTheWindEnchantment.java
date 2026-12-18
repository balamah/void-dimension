package net.balamah.voiddim.enchantments.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

public record LordOfTheWindEnchantment(LevelBasedValue amount) implements EnchantmentEntityEffect {
	public static final MapCodec<LordOfTheWindEnchantment> CODEC = RecordCodecBuilder.mapCodec(instance ->
		instance.group(
				LevelBasedValue.CODEC.fieldOf("amount").forGetter(LordOfTheWindEnchantment::amount)
		).apply(instance, LordOfTheWindEnchantment::new)
	);

	@Override
	public void apply(
		ServerLevel serverLevel, int level, EnchantedItemInUse context,
		Entity target, Vec3 pos
	) {
		if (target instanceof LivingEntity victim && context.itemStack().getItem() == Items.TRIDENT) {
			if (context.owner() != null && context.owner() instanceof Player) {

			}
		}
	}

	@Override
	public MapCodec<? extends EnchantmentEntityEffect> codec() {
		return CODEC;
	}
}
