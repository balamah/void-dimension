package net.balamah.voiddim.enchantments.custom;

import java.util.List;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.WindService;
import net.balamah.voiddim.enchantments.ModEnchantments;
import net.balamah.voiddim.event.ModEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Holder;

public record WindAttackEnchantment(LevelBasedValue amount) implements EnchantmentEntityEffect {
	public static final MapCodec<WindAttackEnchantment> CODEC = RecordCodecBuilder.mapCodec(instance ->
		instance.group(
				LevelBasedValue.CODEC.fieldOf("amount").forGetter(WindAttackEnchantment::amount)
		).apply(instance, WindAttackEnchantment::new)
	);

	private int getWindDefenseLevel(Entity target, ServerLevel serverLevel) {
		if (target instanceof LivingEntity entity) {
			int total = 0;
			ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "wind_defense"));
        	Holder<Enchantment> holder = serverLevel.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);

			for(EquipmentSlot slot : List.of(
				EquipmentSlot.HEAD, EquipmentSlot.CHEST,
				EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
				total += EnchantmentHelper.getItemEnchantmentLevel(holder, entity.getItemBySlot(slot));
			}

			return total;
		}

		return 0;
	}

	@Override
	public void apply(
		ServerLevel serverLevel, int level, EnchantedItemInUse context,
		Entity target, Vec3 pos
	) {
		if (target instanceof LivingEntity victim) {
			if (context.owner() != null && context.owner() instanceof Player) {
				Vec3 direction = WindService.getWindDirection();
				float speed = (WindService.getWindSpeed() + level) / 3 / (getWindDefenseLevel(target, serverLevel) + 1);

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
