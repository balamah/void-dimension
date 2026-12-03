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
	 * Example registration
	 * public static MapCodec<LightningEnchantmentEffect> LIGHTNING_EFFECT =
	 *      register("lightning_effect", LightningEnchantmentEffect.CODEC);
	 */
	
	public static MapCodec<ExampleEnchantment> EXAMPLE = register("example", ExampleEnchantment.CODEC);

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
