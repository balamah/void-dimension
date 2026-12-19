package net.balamah.voiddim.event;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.illager.AbstractIllager;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;

import net.balamah.voiddim.world.dimension.ModDimensions;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.balamah.voiddim.custom.CorruptedEntityKilledTracker;
import net.balamah.voiddim.custom.helpers.*;
import net.balamah.voiddim.effect.ModEffects;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.event.custom.*;

import java.util.Arrays;

import net.balamah.voiddim.VoidDimension;

public class ModEvents {
	public static void registerModEvents() {
		VoidDimension.LOGGER.info("Registering mod events for " + VoidDimension.MOD_ID);

		// Corruption
		CorruptionInDarknessCallback.EVENT.register((entity) -> {
			Level world = entity.level();

			if (world.isClientSide()) {
				return InteractionResult.PASS;
			}

			BlockPos pos = new BlockPos(
				Mth.floor(entity.getX()),
				Mth.floor(entity.getY() + entity.getBbHeight() / 2),
				Mth.floor(entity.getZ())
			);

			int lightLevel = world.getMaxLocalRawBrightness(pos);
			if (lightLevel == 0 && world.dimension() == ModDimensions.VOID_WORLD &&
				ConditionsHelper.isPlayerInSurvival(entity)
			) {
				entity.addEffect(new MobEffectInstance(ModEffects.CORRUPTION, 10, 1));

				return InteractionResult.SUCCESS;
			}

			return InteractionResult.PASS;
		});

		// Corruption or corruption ascension
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
			ServerLevel world = (ServerLevel) entity.level();
			BlockPos entityBlockPos = entity.blockPosition();

			if (entity instanceof ServerPlayer) {
				return;
			}
				
			if (entity.hasEffect(ModEffects.CORRUPTION)) {
				ActionsHelper.spawnEntityAccordingMap(
					world, entityBlockPos, entity, ModConstants.entityCorruptionMap
				);
			}

			if (entity.hasEffect(ModEffects.CORRUPTION_ASCENSION)) {
				ActionsHelper.spawnEntityAccordingMap(
					world, entityBlockPos, entity, ModConstants.entityCorruptionAscensionMap
				);
			}
		});

		// Count kill of the corrupted entity by a player
		ServerLivingEntityEvents.AFTER_DEATH.register((entity, victim) -> {
			if (!(entity instanceof CorruptedHostileEntity ||
				Arrays.asList(ModConstants.corruptionImmuneEntities).contains(entity.getType())
			)) {
				return;
			}

			/*
			 * victim.getEntity() returns causing entity,
			 * bad naming is mojang's fault, not mine
			 */
			if (victim.getEntity() instanceof ServerPlayer player) {
				CorruptedEntityKilledTracker.markKill(player);
			}
		});

		// Villager transformation
		ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register(
			(world, killer, victim, damageSource) -> {
				if (!(killer instanceof AbstractIllager illager &&
					  victim instanceof AbstractVillager villager)
				) {
					return;
				}

				BlockPos victimBlockPos = villager.getOnPos();
				Vec3 victimVec3Position = Vec3.atLowerCornerOf(victimBlockPos);
				LivingEntity corruptedVictim = (LivingEntity) illager.getType().create(
					world, EntitySpawnReason.CONVERSION
				);

				EntityType<?> corruptedVictimType = corruptedVictim.getType();
				boolean isVictimAscendedIllager =
					Arrays.asList(ModConstants.ascendedIllagers).contains(corruptedVictimType);

				corruptedVictim.setPos(victimVec3Position);
				if (isVictimAscendedIllager) {
					ActionsHelper.spawnEntityAccordingMap(
						world, victimBlockPos, corruptedVictim, ModConstants.illagerDescensionMap
					);
				} else {
					world.addFreshEntity(corruptedVictim);
				}
			}
		);

		// TODO: For pashaaaon: create event for the wind changing
	}
}
