package net.balamah.voiddim.enchantments.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.balamah.voiddim.entity.ModEntities;
import net.balamah.voiddim.entity.custom.VoidHarbingerEntity;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

// TODO: Remove ExampleEnchantment(LevelBasedValue amount) enchantment
public record ExampleEnchantment(LevelBasedValue amount) implements EnchantmentEntityEffect {
	public static final MapCodec<ExampleEnchantment> CODEC = RecordCodecBuilder.mapCodec(instance ->
		instance.group(
				LevelBasedValue.CODEC.fieldOf("amount").forGetter(ExampleEnchantment::amount)
		).apply(instance, ExampleEnchantment::new)
	);

	@Override
	public void apply(
		ServerLevel serverLevel, int level, EnchantedItemInUse context,
		Entity target, Vec3 pos
	) {
		serverLevel.addFreshEntity(new VoidHarbingerEntity(ModEntities.VOID_HARBINGER, serverLevel));
		if (target instanceof LivingEntity victim) {
			victim.discard();

			if (context.owner() != null && context.owner() instanceof Player) {
				float numStrikes = this.amount.calculate(level);

				for (float i = 0; i < numStrikes; i++) {
					BlockPos position = victim.blockPosition();
					EntityTypes.PIG.spawn(serverLevel, position, EntitySpawnReason.BUCKET);
				}
			}
		}
	}

	@Override
	public MapCodec<? extends EnchantmentEntityEffect> codec() {
		return CODEC;
	}
}
