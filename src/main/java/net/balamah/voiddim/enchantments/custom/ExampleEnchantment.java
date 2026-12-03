package net.balamah.voiddim.enchantments.custom;

import com.mojang.serialization.MapCodec;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

public record ExampleEnchantment(LevelBasedValue amount) implements EnchantmentEntityEffect {

	@Override
	public void apply(
		ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse item,
		Entity entity, Vec3 position
	) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'apply'");
	}

	@Override
	public MapCodec<? extends EnchantmentEntityEffect> codec() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'codec'");
	}
}
