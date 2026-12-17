package net.balamah.voiddim.custom.helpers;

import net.balamah.voiddim.entity.custom.VoidSphereEntity;
import net.balamah.voiddim.entity.custom.base.BossEntity;
import net.balamah.voiddim.effect.ModDamageSources;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.entity.SignTextSlot;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Map;

public class ActionsHelper {
	public static void disableShield(Player target) {
		if (!target.isBlocking()) {
			return;
		}

		ItemStack activeItemStack = target.getUseItem();
		Item activeItem = activeItemStack.getItem();
		if (activeItem == Items.SHIELD) {
			target.getCooldowns().addCooldown(activeItemStack, 100);
			target.releaseUsingItem();
			target.stopUsingItem();

			playSoundFromEntity(target, SoundEvents.SHIELD_BREAK);
		}
	}

	public static void playSoundFromEntity(Entity entity, SoundEvent sound) {
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();

		Level world = entity.level();
		
		world.playSound(null, x, y, z, sound, SoundSource.AMBIENT, 2f, 1.0f);
	}

	public static void playSoundFromEntity(
		Entity entity, Holder.Reference<SoundEvent> sound
	) {
		playSoundFromEntity(entity, sound.value());
	}

	/**
	 * @param signLines is an String[] array of 4 elements max. Which looks like {"First", "second", "third", "fourth"}
	 */
	public static void setSignText(SignBlockEntity signBlockEntity, String[] signLines) {
		SignText.Mutable signText = signBlockEntity.getText(SignTextSlot.FRONT).asMutable();

		for (int i = 0; i < signLines.length; i++) {
			String signLineText = signLines[i];
			signText.setLine(i, Component.literal(signLineText));
		}

		signBlockEntity.setText(signText.asImmutable(), SignTextSlot.FRONT);
	}

	public static void createShockWave(
		ServerLevel world, LivingEntity entity, float radius, int effectsDuration
	) {
		world.explode(
			entity, null, VoidSphereEntity.EXPLOSION_BEHAVIOR,
			entity.getX(), entity.getY(), entity.getZ(),
			radius, false, Level.ExplosionInteraction.TRIGGER,
			ParticleTypes.GUST_EMITTER_SMALL, ParticleTypes.GUST_EMITTER_LARGE,
			WeightedList.of(), ModSounds.SHOCKWAVE
		);

		List<LivingEntity> entities = entity.level()
			.getEntitiesOfClass(
				LivingEntity.class,
				entity.getBoundingBox().inflate(radius),
				e -> !e.isSpectator()
			);

		for (LivingEntity target : entities) {
			if (target instanceof BossEntity || !ConditionsHelper.isTargetVisible(entity, target)) {
				continue;
			}

			for (Holder<MobEffect> effect : ModConstants.shockWaveEffects) {
				int amplifier = (effect != MobEffects.WEAKNESS) ? 2 : 0;
				target.addEffect(new MobEffectInstance(effect, effectsDuration, amplifier));
				target.hurtServer(world, ModDamageSources.shockWave(world), 15f);

				breakShield(target);
			}
		}
	}

	public static void breakShield(LivingEntity target) {
		if (!(target instanceof Player player)) {
			return;
		}

		ItemStack stack = player.getUseItem();

		if (stack.is(Items.SHIELD)) {
			EquipmentSlot slot = (player.getUsedItemHand() == InteractionHand.MAIN_HAND)
					? EquipmentSlot.MAINHAND
					: EquipmentSlot.OFFHAND;

			stack.hurtAndBreak(150, player, slot);

			playSoundFromEntity(target, SoundEvents.SHIELD_BREAK);
		}
	}

	public static void playSound(
		Level world, SoundEvent sound, Vec3 position, SoundSource category,
		float volume, float pitch
	) {
		playSound(world, sound, position.x, position.y, position.z, category, volume, pitch);
	}

	public static void playSound(
		Level world, SoundEvent sound, double x, double y, double z, SoundSource category,
		float volume, float pitch
	) {
		world.playSound(null, x, y, z, sound, category, volume, pitch);
	}

	public static void sendMessageToNearbyPlayers(
		ServerLevel world, Vec3 center, double radius, String message
	) {
        AABB box = new AABB(
            center.x - radius, center.y - radius, center.z - radius,
            center.x + radius, center.y + radius, center.z + radius
        );

	        for (ServerPlayer player : world.players()) {
	            if (box.contains(player.position())) {
	                player.sendSystemMessage(Component.literal(message));
	            }
	        }
	}

	@SuppressWarnings("unchecked")
	public static void spawnEntityAccordingMap(
		ServerLevel world, BlockPos entityBlockPos,
		LivingEntity entity, Map<EntityType<?>, EntityType<?>> map
	) {
		EntityType<? extends LivingEntity> newEntityType =
			(EntityType<? extends LivingEntity>) map.get(entity.getType());

		if (newEntityType == null) {
			return;
		}

		LivingEntity corruptedEntity = newEntityType.create(
			world, null, entityBlockPos, EntitySpawnReason.MOB_SUMMONED, true, false
		);
		if (corruptedEntity instanceof Mob mob) {
			mob.finalizeSpawn(
				world,
				world.getCurrentDifficultyAt(entityBlockPos),
				EntitySpawnReason.MOB_SUMMONED,
				null
			);
		}

		world.addFreshEntity(corruptedEntity);
	}
}
