package net.balamah.voiddim.custom.helpers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.balamah.voiddim.block.ModBlocks;
import net.balamah.voiddim.entity.ModEntities;
import net.balamah.voiddim.item.ModItems;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.core.Holder;

public class ModConstants {
	public static final EntityType<?>[] corruptionImmuneEntities = {
		ModEntities.ASCENDED_PILLAGER,
		ModEntities.ASCENDED_VINDICATOR,
		ModEntities.ASCENDED_EVOKER,
		ModEntities.ASCENDED_VEX,
		ModEntities.CORRUPTED_BLAZE,
		ModEntities.CORRUPTED_CREEPER,
		ModEntities.CORRUPTED_SPIDER,
		ModEntities.HOLLOWED_ALPHA_STEVE,
		ModEntities.ZOMBIFIED_ALPHA_STEVE,
		ModEntities.VOID_MAW,
		ModEntities.NULL,
		ModEntities.STARING_CAT,
		ModEntities.STARING_DOG,
		ModEntities.HOLLOW_KNIGHT,
		EntityTypes.ILLUSIONER,
		EntityTypes.VINDICATOR,
		EntityTypes.PILLAGER,
		EntityTypes.EVOKER,
		EntityTypes.ZOMBIE,
		EntityTypes.SKELETON,
		EntityTypes.SKELETON_HORSE,
		EntityTypes.ZOMBIE_HORSE,
		EntityTypes.WITHER,
		EntityTypes.WITHER_SKELETON,
		EntityTypes.CREAKING
	};

	public static final EntityType<?>[] ascendedIllagers = {
		ModEntities.ASCENDED_VINDICATOR,
		ModEntities.ASCENDED_PILLAGER,
		ModEntities.ASCENDED_EVOKER,
		ModEntities.ASCENDED_ILLUSIONER
	};

	public static final Item[] littingItems = {
		Items.FLINT_AND_STEEL, Items.FIRE_CHARGE, ModItems.CORRUPTED_FIRE_CHARGE
	};

	public static final Map<EntityType<?>, EntityType<?>> entityCorruptionMap =
		new HashMap<EntityType<?>, EntityType<?>>();

	public static final Map<EntityType<?>, EntityType<?>> entityCorruptionAscensionMap =
		new HashMap<EntityType<?>, EntityType<?>>();

	public static final Map<EntityType<?>, EntityType<?>> illagerDescensionMap =
		new HashMap<EntityType<?>, EntityType<?>>();

	public static final List<Holder<MobEffect>> shockWaveEffects = List.of(
		MobEffects.SLOWNESS,
		MobEffects.BLINDNESS,
		MobEffects.WEAKNESS
	);

	public static final List<Block> dangerousBlocks = List.of(
		Blocks.AIR, Blocks.LAVA, Blocks.COBWEB
	);

	public static Block[] irreplaceableBlocks = {
			Blocks.BEDROCK, Blocks.OBSIDIAN, Blocks.AIR, Blocks.LADDER,
			Blocks.TORCH, Blocks.REDSTONE_TORCH, Blocks.SOUL_TORCH, Blocks.COPPER_TORCH,
			Blocks.WALL_TORCH, Blocks.REDSTONE_WALL_TORCH, Blocks.SOUL_WALL_TORCH,
			Blocks.COPPER_WALL_TORCH, Blocks.LANTERN, Blocks.SOUL_LANTERN,
			ModBlocks.CORRUPTED_TORCH, ModBlocks.CORRUPTED_WALL_TORCH, ModBlocks.CORRUPTED_LANTERN
	};

	// TODO: Complete dopplerTransformationOptions 
	public static EntityType<?>[] dopplerTransformationOptions = {
		EntityTypes.ZOMBIE
	};

	static {
		entityCorruptionMap.put(EntityTypes.VILLAGER, EntityTypes.PILLAGER);
		entityCorruptionMap.put(EntityTypes.SPIDER, ModEntities.CORRUPTED_SPIDER);
		entityCorruptionMap.put(EntityTypes.CREEPER, ModEntities.CORRUPTED_CREEPER);
		entityCorruptionMap.put(EntityTypes.BLAZE, ModEntities.CORRUPTED_BLAZE);
		entityCorruptionMap.put(EntityTypes.CAT, ModEntities.STARING_CAT);
		entityCorruptionMap.put(EntityTypes.WOLF, ModEntities.WEREWOLF);
		entityCorruptionMap.put(EntityTypes.ENDERMAN, ModEntities.CORRUPTED_STALKER);
		entityCorruptionMap.put(EntityTypes.IRON_GOLEM, ModEntities.SHATTERED_SENTINEL_MASTER);
		entityCorruptionMap.put(EntityTypes.PHANTOM, ModEntities.VOID_MAW);
		entityCorruptionMap.put(EntityTypes.ALLAY, EntityTypes.VEX);

		entityCorruptionAscensionMap.put(EntityTypes.PILLAGER, ModEntities.ASCENDED_PILLAGER);
		entityCorruptionAscensionMap.put(EntityTypes.VINDICATOR, ModEntities.ASCENDED_VINDICATOR);
		entityCorruptionAscensionMap.put(EntityTypes.EVOKER, ModEntities.ASCENDED_EVOKER);
		entityCorruptionAscensionMap.put(EntityTypes.VEX, ModEntities.ASCENDED_VEX);
		entityCorruptionAscensionMap.put(ModEntities.CORRUPTED_STALKER, ModEntities.VOID_HARBINGER);
		entityCorruptionAscensionMap.put(ModEntities.SHATTERED_SENTINEL, ModEntities.SHATTERED_SENTINEL_MASTER);
		entityCorruptionAscensionMap.put(ModEntities.CORRUPTED_PLAYER, ModEntities.AGGRESSIVE_NULL);
		entityCorruptionAscensionMap.put(ModEntities.AGGRESSIVE_NULL, ModEntities.VOID_BOUND_SERVANT);
		entityCorruptionAscensionMap.put(ModEntities.GHOST, ModEntities.VOID_HANGMAN);
		entityCorruptionAscensionMap.put(ModEntities.VOID_HANGMAN, ModEntities.EYE_BRIGHT);
		entityCorruptionAscensionMap.put(EntityTypes.CREAKING, ModEntities.UNKNOWN_ONE);

		illagerDescensionMap.put(ModEntities.ASCENDED_EVOKER, EntityTypes.EVOKER);
		illagerDescensionMap.put(ModEntities.ASCENDED_PILLAGER, EntityTypes.PILLAGER);
		illagerDescensionMap.put(ModEntities.ASCENDED_VINDICATOR, EntityTypes.VINDICATOR);
		illagerDescensionMap.put(ModEntities.ASCENDED_ILLUSIONER, EntityTypes.ILLUSIONER);
	}
}
