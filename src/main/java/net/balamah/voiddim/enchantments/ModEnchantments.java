package net.balamah.voiddim.enchantments;

import com.mojang.serialization.MapCodec;

import net.balamah.voiddim.enchantments.custom.*;
import net.balamah.voiddim.VoidDimension;

import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Registry;

public class ModEnchantments {
	/*
	 * TODO: For pashaaon: create enchantments
	 * - [ ] Lord of the winds	:: trident
	 *   Moves wind according to the trident's direction
	 * - [ ] Wind attack		:: swords
	 *   Knockback but with wind. Strength depends on the enchantment level
	 * - [ ] Wind defense		:: armor
	 *   Defense against knockback. Strength depends on the enchantment level
	 */
	
	public static MapCodec<LordOfTheWindEnchantment> LORD_OF_THE_WIND = register("lord_of_the_wind", LordOfTheWindEnchantment.CODEC);
	public static MapCodec<WindAttackEnchantment> WIND_ATTACK = register("wind_attack", WindAttackEnchantment.CODEC);
	public static MapCodec<WindDefenseEnchantment> WIND_DEFENSE = register("wind_defense", WindDefenseEnchantment.CODEC);

	public static void registerModEnchantments() {
		VoidDimension.LOGGER.info("Registering EnchantmentEffects for" + VoidDimension.MOD_ID);
	}

	private static <T extends EnchantmentEntityEffect>
		MapCodec<T> register(String id, MapCodec<T> codec)
	{
		return Registry.register(
			BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE,
			Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, id),
			codec
		);
	}
}
