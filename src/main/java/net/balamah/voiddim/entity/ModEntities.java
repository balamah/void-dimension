package net.balamah.voiddim.entity;

import net.balamah.voiddim.entity.custom.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.block.ModBlocks;

public class ModEntities {
	public static final EntityType<MantisEntity> MANTIS =
		register(
			"mantis",
			MantisEntity.class,
			EntityType.Builder.of(MantisEntity::new, MobCategory.CREATURE)
			.sized(1f, 2.5f)
		);

	public static final EntityType<SnowmanEntity> SNOWMAN =
		register(
			"snowman",
			SnowmanEntity.class,
			EntityType.Builder.of(SnowmanEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 1.95f)
		);

	public static final EntityType<CorruptedStalkerEntity> CORRUPTED_STALKER =
		register(
			"corrupted_stalker",
			CorruptedStalkerEntity.class,
			EntityType.Builder.of(CorruptedStalkerEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 2.9F)
		);

	public static final EntityType<ShatteredSentinelEntity> SHATTERED_SENTINEL =
		register(
			"shattered_sentinel",
			ShatteredSentinelEntity.class,
			EntityType.Builder.of(ShatteredSentinelEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 1.95f)
		);

	public static final EntityType<WerewolfEntity> WEREWOLF =
		register(
			"werewolf",
			WerewolfEntity.class,
			EntityType.Builder.of(WerewolfEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 1.95f)
		);

	public static final EntityType<HollowedBeastEntity> HOLLOWED_BEAST =
		register(
			"hollowed_beast",
			HollowedBeastEntity.class,
			EntityType.Builder.of(HollowedBeastEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 1.95f)
		);

	public static final EntityType<ShatteredSentinelMasterEntity> SHATTERED_SENTINEL_MASTER =
		register(
			"shattered_sentinel_master",
			ShatteredSentinelMasterEntity.class,
			EntityType.Builder.of(ShatteredSentinelMasterEntity::new, MobCategory.CREATURE)
			.sized(1F, 2.8f)
		);

	public static final EntityType<VoidMawEntity> VOID_MAW =
		register(
			"void_maw",
			VoidMawEntity.class,
			EntityType.Builder.of(VoidMawEntity::new, MobCategory.CREATURE)
			.sized(0.8F, 0.8F)
		);

	public static final EntityType<VoidHarbingerEntity> VOID_HARBINGER =
		register(
			"void_harbinger",
			VoidHarbingerEntity.class,
			EntityType.Builder.of(VoidHarbingerEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 3.0F)
		);

	public static final EntityType<WormOfCorruptionEntity> WORM_OF_CORRUPTION =
		register(
			"worm_of_corruption",
			WormOfCorruptionEntity.class,
			EntityType.Builder.of(WormOfCorruptionEntity::new, MobCategory.CREATURE)
			.sized(1.2F, 2.5f)
		);

	public static final EntityType<HollowedAlphaSteveEntity> HOLLOWED_ALPHA_STEVE =
		register(
			"hollowed_alpha_steve",
			HollowedAlphaSteveEntity.class,
			EntityType.Builder.<HollowedAlphaSteveEntity>of(HollowedAlphaSteveEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<ZombifiedAlphaSteveEntity> ZOMBIFIED_ALPHA_STEVE =
		register(
			"zombified_alpha_steve",
			ZombifiedAlphaSteveEntity.class,
			EntityType.Builder.<ZombifiedAlphaSteveEntity>of(ZombifiedAlphaSteveEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<NullEntity> NULL =
		register(
			"null",
			NullEntity.class,
			EntityType.Builder.<NullEntity>of(NullEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<AggressiveNullEntity> AGGRESSIVE_NULL =
		register(
			"aggressive_null",
			AggressiveNullEntity.class,
			EntityType.Builder.<AggressiveNullEntity>of(AggressiveNullEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<Entity303> ENTITY303 =
		register(
			"entity303",
			Entity303.class,
			EntityType.Builder.<Entity303>of(Entity303::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<CorruptedPlayerEntity> CORRUPTED_PLAYER =
		register(
			"corrupted_player",
			CorruptedPlayerEntity.class,
			EntityType.Builder.<CorruptedPlayerEntity>of(CorruptedPlayerEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 1.8f)
		);

	public static final EntityType<VoidLightningEntity> VOID_LIGHTNING_BOLT = register(
		"void_lightning_bolt",
		VoidLightningEntity.class,
		EntityType.Builder.of(VoidLightningEntity::new, MobCategory.MISC)
			.noLootTable()
			.noSave()
			.sized(0.0F, 0.0F)
			.clientTrackingRange(16)
			.updateInterval(Integer.MAX_VALUE)
	);

	public static final EntityType<StaringCatEntity> STARING_CAT = register(
		"staring_cat",
		StaringCatEntity.class,
		EntityType.Builder.of(StaringCatEntity::new, MobCategory.CREATURE)
		.sized(0.6F, 0.7F)
	);

	public static final EntityType<StaringDogEntity> STARING_DOG = register(
		"staring_dog",
		StaringDogEntity.class,
		EntityType.Builder.of(StaringDogEntity::new, MobCategory.CREATURE)
		.sized(0.6F, 0.85F)
	);

	public static final EntityType<CorruptedBlazeEntity> CORRUPTED_BLAZE = register(
		"corrupted_blaze",
		CorruptedBlazeEntity.class,
		EntityType.Builder.of(CorruptedBlazeEntity::new, MobCategory.MONSTER)
		.fireImmune().sized(0.6F, 1.8F).clientTrackingRange(8)
	);

	public static final EntityType<CorruptedCreeperEntity> CORRUPTED_CREEPER = register(
		"corrupted_creeper",
		CorruptedCreeperEntity.class,
		EntityType.Builder.of(CorruptedCreeperEntity::new, MobCategory.MONSTER)
		.sized(0.6F, 1.7F).clientTrackingRange(8)
	);

	public static final EntityType<CorruptedSpiderEntity> CORRUPTED_SPIDER = register(
		"corrupted_spider",
		CorruptedSpiderEntity.class,
		EntityType.Builder.of(CorruptedSpiderEntity::new, MobCategory.MONSTER)
		.sized(1.4F, 0.9F).eyeHeight(0.65F)
		.passengerAttachments(0.765F).clientTrackingRange(8)
	);

	public static final EntityType<SmallCorruptedFireballEntity> SMALL_CORRUPTED_FIREBALL =
		register(
			"small_fireball",
			SmallCorruptedFireballEntity.class,
				EntityType.Builder.
				<SmallCorruptedFireballEntity>
				of(SmallCorruptedFireballEntity::new, MobCategory.MISC)
				.noLootTable()
				.sized(0.3125F, 0.3125F)
				.clientTrackingRange(4)
				.updateInterval(10)
		);

	public static final EntityType<VoidSphereEntity> VOID_SPHERE =
		register("void_sphere",
				 VoidSphereEntity.class,
				 EntityType.Builder.
				 <VoidSphereEntity>of(VoidSphereEntity::new, MobCategory.MISC)
				 .noLootTable()
				 .sized(0.3125F, 0.3125F)
				 .eyeHeight(0.0F)
				 .clientTrackingRange(4)
				 .updateInterval(10));

	public static final EntityType<ThrownBlockEntity> THROWN_BLOCK = register(
		"thrown_block",
		ThrownBlockEntity.class,
		EntityType.Builder.<ThrownBlockEntity>of(ThrownBlockEntity::new, MobCategory.MISC)
			.noLootTable()
			.sized(1F, 1F)
			.clientTrackingRange(10)
			.updateInterval(20)
	);

	public static final EntityType<CorruptedWarriorEntity> CORRUPTED_WARRIOR =
		register("corrupted_warrior",
				 CorruptedWarriorEntity.class,
				 EntityType.Builder.of(CorruptedWarriorEntity::new, MobCategory.CREATURE)
				 .sized(1.6F, 2.9F));

	public static final EntityType<VoidBoundServantEntity> VOID_BOUND_SERVANT =
		register("void_bound_servant",
				 VoidBoundServantEntity.class,
				 EntityType.Builder.of(VoidBoundServantEntity::new, MobCategory.CREATURE)
				 .sized(0.8F, 2.3F));
	
	public static final EntityType<DarkGraspEntity> DARK_GRASP = register(
		"dark_grasp",
		DarkGraspEntity.class,
		EntityType.Builder.<DarkGraspEntity>of(DarkGraspEntity::new, MobCategory.MISC)
			.noLootTable()
			.sized(0.5F, 0.8F)
			.clientTrackingRange(6)
			.updateInterval(2)
	);

	public static final EntityType<EyeBrightEntity> EYE_BRIGHT =
		register(
			"eye_bright",
			EyeBrightEntity.class,
			EntityType.Builder.of(EyeBrightEntity::new, MobCategory.CREATURE)
			.sized(0.6F, 2.4F)
		);

	public static final EntityType<EyeBrightHeadEntity> EYE_BRIGHT_HEAD = register(
		"wither_skull",
		EyeBrightHeadEntity.class,
		EntityType.Builder.<EyeBrightHeadEntity>of(EyeBrightHeadEntity::new, MobCategory.MISC)
			.noLootTable()
			.sized(0.3125F, 0.3125F)
			.clientTrackingRange(4)
			.updateInterval(10)
	);

	public static final EntityType<BedrockBombEntity> BEDROCK_BOMB = register(
		"bedrock_bomb",
		BedrockBombEntity.class,
		EntityType.Builder.<BedrockBombEntity>of(BedrockBombEntity::new, MobCategory.MISC)
			.noLootTable()
			.fireImmune()
			.sized(0.98F, 0.98F)
			.eyeHeight(0.15F)
			.clientTrackingRange(10)
			.updateInterval(10)
	);

	public static final EntityType<ConsumedSoulEntity> CONSUMED_SOUL =
		register(
			"consumed_soul",
			ConsumedSoulEntity.class,
			EntityType.Builder.<ConsumedSoulEntity>of(ConsumedSoulEntity::new, MobCategory.MISC)
			.noLootTable().sized(0.5f, 0.5f)
			.eyeHeight(0.0F) .clientTrackingRange(4).updateInterval(10)
		);

	public static final EntityType<VengefulSpiritEntity> VENGEFUL_SPIRIT =
		register(
			"vengeful_spirit",
			VengefulSpiritEntity.class,
			EntityType.Builder.<VengefulSpiritEntity>of(VengefulSpiritEntity::new, MobCategory.MISC)
			.noLootTable().sized(0.5f, 0.5f)
			.eyeHeight(0.0F) .clientTrackingRange(4).updateInterval(10)
		);

	public static final EntityType<MashaEntity> MASHA =
		register(
			"masha",
			MashaEntity.class,
			EntityType.Builder.<MashaEntity>of(MashaEntity::new, MobCategory.CREATURE)
			.sized(0.6f, 2f)
		);

	public static final EntityType<MaleGoatEntity> MALE_GOAT =
		register(
			"male_goat",
			MaleGoatEntity.class,
			EntityType.Builder.<MaleGoatEntity>of(MaleGoatEntity::new, MobCategory.CREATURE)
			.noLootTable().sized(0.9F, 1.3F)
		);

	public static final EntityType<HollowKnightEntity> HOLLOW_KNIGHT =
		register(
			"hollow_knight",
			HollowKnightEntity.class,
			EntityType.Builder.<HollowKnightEntity>of(HollowKnightEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 1.3F)
		);

	public static final EntityType<DopplerEntity> DOPPLER =
		register(
			"doppler",
			DopplerEntity.class,
			EntityType.Builder.<DopplerEntity>of(DopplerEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 0.3F)
		);

	public static final EntityType<FacelessEntity> FACELESS =
		register(
			"faceless",
			FacelessEntity.class,
			EntityType.Builder.<FacelessEntity>of(FacelessEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 2.1F)
		);

	public static final EntityType<GhostEntity> GHOST =
		register(
			"ghost",
			GhostEntity.class,
			EntityType.Builder.<GhostEntity>of(GhostEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 2.0F)
		);

	public static final EntityType<GloomShepherdEntity> GLOOM_SHEPHERD =
		register(
			"gloom_shepherd",
			GloomShepherdEntity.class,
			EntityType.Builder.<GloomShepherdEntity>of(GloomShepherdEntity::new, MobCategory.MONSTER)
			.sized(0.7F, 2.0F)
		);

	public static final EntityType<HoveringInfernoEntity> HOVERING_INFERNO =
		register(
			"hovering_inferno",
			HoveringInfernoEntity.class,
			EntityType.Builder.<HoveringInfernoEntity>of(HoveringInfernoEntity::new, MobCategory.MONSTER)
			.sized(1.2F, 2.0F)
		);

	public static final EntityType<MemorySeekerEntity> MEMORY_SEEKER =
		register(
			"memory_seeker",
			MemorySeekerEntity.class,
			EntityType.Builder.<MemorySeekerEntity>of(MemorySeekerEntity::new, MobCategory.MONSTER)
			.sized(1.2F, 2.5F)
		);

	public static final EntityType<ObsidianGluttonEntity> OBSIDIAN_GLUTTON =
		register(
			"obsidian_glutton",
			ObsidianGluttonEntity.class,
			EntityType.Builder.<ObsidianGluttonEntity>of(ObsidianGluttonEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 1.6F)
		);

	public static final EntityType<UnknownOneEntity> UNKNOWN_ONE =
		register(
			"unknown_one",
			UnknownOneEntity.class,
			EntityType.Builder.<UnknownOneEntity>of(UnknownOneEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 2.5F)
		);

	public static final EntityType<UnravelerEntity> UNRAVELER =
		register(
			"unraveler",
			UnravelerEntity.class,
			EntityType.Builder.<UnravelerEntity>of(UnravelerEntity::new, MobCategory.MONSTER)
			.sized(1.2F, 3.3F)
		);

	public static final EntityType<VoidHangmanEntity> VOID_HANGMAN =
		register(
			"void_hangman",
			VoidHangmanEntity.class,
			EntityType.Builder.<VoidHangmanEntity>of(VoidHangmanEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 1.8F)
		);

	public static final EntityType<VoidTwinEntity> VOID_TWIN =
		register(
			"void_twin",
			VoidTwinEntity.class,
			EntityType.Builder.<VoidTwinEntity>of(VoidTwinEntity::new, MobCategory.MONSTER)
			.sized(1.2F, 2.0F)
		);

	public static final EntityType<WatcherEntity> WATCHER =
		register(
			"watcher",
			WatcherEntity.class,
			EntityType.Builder.<WatcherEntity>of(WatcherEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 3.0F)
		);

	public static final EntityType<AscendedVindicatorEntity> ASCENDED_VINDICATOR =
		register(
			"ascended_vindicator",
			AscendedVindicatorEntity.class,
			EntityType.Builder.<AscendedVindicatorEntity>of(AscendedVindicatorEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 2.0F)
		);

	public static final EntityType<AscendedPillagerEntity> ASCENDED_PILLAGER =
		register(
			"ascended_pillager",
			AscendedPillagerEntity.class,
			EntityType.Builder.<AscendedPillagerEntity>of(AscendedPillagerEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 2.0F)
		);

	public static final EntityType<AscendedEvokerEntity> ASCENDED_EVOKER =
		register(
			"ascended_evoker",
			AscendedEvokerEntity.class,
			EntityType.Builder.<AscendedEvokerEntity>of(AscendedEvokerEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 2.0F)
		);

	public static final EntityType<AscendedIllusionerEntity> ASCENDED_ILLUSIONER =
		register(
			"ascended_illusioner",
			AscendedIllusionerEntity.class,
			EntityType.Builder.<AscendedIllusionerEntity>of(AscendedIllusionerEntity::new, MobCategory.MONSTER)
			.sized(0.6F, 2.0F)
		);

	public static final EntityType<AscendedVexEntity> ASCENDED_VEX = register(
		"ascended_vex",
		AscendedVexEntity.class,
		EntityType.Builder.of(AscendedVexEntity::new, MobCategory.MONSTER)
			.fireImmune()
			.sized(0.4F, 0.8F)
			.eyeHeight(0.51875F)
			.passengerAttachments(0.7375F)
			.ridingOffset(0.04F)
			.clientTrackingRange(8)
	);

	public static final EntityType<CorruptedSheepEntity> CORRUPTED_SHEEP = register(
		"corrupted_sheep",
		CorruptedSheepEntity.class,
		EntityType.Builder.of(CorruptedSheepEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 1.3F)
			.eyeHeight(1.235F)
			.passengerAttachments(1.2375F)
			.clientTrackingRange(10)
	);

	public static final EntityType<FractureEntity> FRACTURE = register(
		"fracture",
		FractureEntity.class,
		EntityType.Builder.of(FractureEntity::new, MobCategory.MONSTER)
			.sized(0.9F, 1.5F)
			.eyeHeight(1.235F)
			.passengerAttachments(1.2375F)
			.clientTrackingRange(10)
	);

	public static final EntityType<FractureLegsEntity> FRACTURE_LEGS = register(
		"fracture_legs",
		FractureLegsEntity.class,
		EntityType.Builder.of(FractureLegsEntity::new, MobCategory.MONSTER)
			.sized(0.5F, 0.9F)
			.eyeHeight(1.235F)
			.passengerAttachments(1.2375F)
			.clientTrackingRange(10)
	);

	/*
	 * Looks bad, but it should be this way.
	 * Otherwise entities will not spawn on servers
	 */
	public static void registerEntityAttributes() {
		FabricDefaultAttributeRegistry.register(ModEntities.MANTIS, MantisEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.SNOWMAN, SnowmanEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_STALKER, CorruptedStalkerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.SHATTERED_SENTINEL, ShatteredSentinelEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WEREWOLF, WerewolfEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.HOLLOWED_BEAST, HollowedBeastEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.SHATTERED_SENTINEL_MASTER, ShatteredSentinelMasterEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.VOID_MAW, VoidMawEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.VOID_HARBINGER, VoidHarbingerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WORM_OF_CORRUPTION, WormOfCorruptionEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_BLAZE, CorruptedBlazeEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_CREEPER, CorruptedCreeperEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_SPIDER, CorruptedSpiderEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.HOLLOWED_ALPHA_STEVE, HollowedAlphaSteveEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ZOMBIFIED_ALPHA_STEVE, ZombifiedAlphaSteveEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.NULL, NullEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.AGGRESSIVE_NULL, AggressiveNullEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ENTITY303, Entity303.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_PLAYER, CorruptedPlayerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.STARING_CAT, StaringCatEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.STARING_DOG, StaringDogEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.EYE_BRIGHT, EyeBrightEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_WARRIOR, CorruptedWarriorEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.VOID_BOUND_SERVANT, VoidBoundServantEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.MASHA, MashaEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.MALE_GOAT, MaleGoatEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.HOLLOW_KNIGHT, HollowKnightEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.DOPPLER, DopplerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.FACELESS, FacelessEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.GHOST, GhostEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.GLOOM_SHEPHERD, GloomShepherdEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.HOVERING_INFERNO, HoveringInfernoEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.MEMORY_SEEKER, MemorySeekerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.OBSIDIAN_GLUTTON, ObsidianGluttonEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.UNKNOWN_ONE, UnknownOneEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.UNRAVELER, UnravelerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.VOID_HANGMAN, VoidHangmanEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.VOID_TWIN, VoidTwinEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.WATCHER, WatcherEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ASCENDED_VINDICATOR, AscendedVindicatorEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ASCENDED_PILLAGER, AscendedPillagerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ASCENDED_EVOKER, AscendedEvokerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ASCENDED_ILLUSIONER, AscendedIllusionerEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.ASCENDED_VEX, AscendedVexEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.CORRUPTED_SHEEP, CorruptedSheepEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.FRACTURE, FractureEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.FRACTURE_LEGS, FractureLegsEntity.createAttributes());
	}

	@SuppressWarnings("unchecked")
	protected static final EntityType<? extends Mob>[] spawnRestrictedEntities =
		new EntityType[] {
			ModEntities.VOID_MAW,
			ModEntities.CORRUPTED_STALKER,
			ModEntities.SHATTERED_SENTINEL,
			ModEntities.WEREWOLF,
			ModEntities.HOLLOWED_BEAST,
			ModEntities.SHATTERED_SENTINEL_MASTER,
			ModEntities.VOID_HARBINGER,
			ModEntities.WORM_OF_CORRUPTION,
			ModEntities.CORRUPTED_BLAZE,
			ModEntities.CORRUPTED_CREEPER,
			ModEntities.CORRUPTED_SPIDER,
			ModEntities.HOLLOWED_ALPHA_STEVE,
			ModEntities.ZOMBIFIED_ALPHA_STEVE,
			ModEntities.NULL,
			ModEntities.AGGRESSIVE_NULL,
			ModEntities.STARING_CAT,
			ModEntities.STARING_DOG,
			ModEntities.EYE_BRIGHT,
		};

	@SuppressWarnings("unchecked")
	protected static final EntityType<? extends Mob>[] spawnAbyssRestrictedEntities =
		new EntityType[] {
			ModEntities.MANTIS,
			ModEntities.SNOWMAN,
			ModEntities.MASHA,
			ModEntities.MALE_GOAT,
			ModEntities.HOLLOW_KNIGHT
		};

	public static void registerModEntities() {
		VoidDimension.LOGGER.info("Registering mod entities for " + VoidDimension.MOD_ID);
	}

	public static void registerSpawnRestrictions() {
		VoidDimension.LOGGER.info(
			"Registering mob spawn restrictions for " + VoidDimension.MOD_ID
		);

		for (EntityType<? extends Mob> entityType : spawnRestrictedEntities) {
			SpawnPlacements.register(
				entityType,
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				ModEntities::canSpawnOnSolidGround
			);
		}
	}

	public static void registerAbyssSpawnRestrictions() {
		VoidDimension.LOGGER.info(
			"Registering mob spawn restrictions in abyss for " + VoidDimension.MOD_ID
		);

		for (EntityType<? extends Mob> entityType : spawnAbyssRestrictedEntities) {
			SpawnPlacements.register(
				entityType,
				SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(type, level, reason, pos, random) ->
					level.getBlockState(pos.below()).is(ModBlocks.ABYSSIUM)
			);
		}
	}

	/**
	 * The 26.3 port changed the default {@link net.minecraft.world.level.block.state.BlockBehaviour.Properties}
	 * spawn predicate used by {@link Mob#checkMobSpawnRules}.  The void's generated terrain is made from
	 * custom blocks, so that predicate rejects every otherwise-valid natural spawn.  The placement type still
	 * checks that the mob has clear space; this predicate only requires a solid surface beneath it.
	 */
	private static boolean canSpawnOnSolidGround(
		EntityType<? extends Mob> type,
		net.minecraft.world.level.ServerLevelAccessor level,
		net.minecraft.world.entity.EntitySpawnReason reason,
		net.minecraft.core.BlockPos pos,
		net.minecraft.util.RandomSource random
	) {
		var groundPos = pos.below();
		return level.getBlockState(groundPos).isFaceSturdy(level, groundPos, Direction.UP);
	}

	protected static <T extends Entity> EntityType<T>
		register(String name, Class<T> entityClass, EntityType.Builder<T> entityBuilder)
	{
		ResourceKey<EntityType<?>> key =
			ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, name)
		);

		return Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, name),
			entityBuilder.build(key)
		);
	}

}
