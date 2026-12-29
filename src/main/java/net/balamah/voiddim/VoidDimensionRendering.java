package net.balamah.voiddim;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.model.monster.vex.VexModel;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.fabricmc.api.ClientModInitializer;
import net.balamah.voiddim.custom.NonLivingEntitySpecs;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.particle.ModParticleTypes;
import net.balamah.voiddim.custom.BipedEntitySpecs;
import net.balamah.voiddim.custom.EntitySpecs;
import net.balamah.voiddim.entity.ModEntities;
import net.balamah.voiddim.block.ModBlocks;
import net.balamah.voiddim.entity.custom.*;
import net.balamah.voiddim.entity.client.*;

import java.util.List;

public class VoidDimensionRendering implements ClientModInitializer {
	protected Block[] blocksForTransparency = {
		ModBlocks.VOID_FLOWER, ModBlocks.POTTED_VOID_FLOWER,
		ModBlocks.CORRUPTED_FIRE
	};

	protected List<EntitySpecs<? extends LivingEntity>> entitySpecs =
		List.of(new EntitySpecs<>(ModEntities.MANTIS,             				
								  MantisModel.MANTIS,
								  MantisModel.getTexturedModelData(),
								  MantisRenderer::new),
				new EntitySpecs<>(ModEntities.SNOWMAN,             				
								  SnowmanModel.SNOWMAN,
								  SnowmanModel.getTexturedModelData(),
								  SnowmanRenderer::new),
				new EntitySpecs<>(ModEntities.CORRUPTED_STALKER,             				
								  CorruptedStalkerModel.CORRUPTED_STALKER,
								  CorruptedStalkerModel.getTexturedModelData(),
								  CorruptedStalkerRenderer::new),
				new EntitySpecs<>(ModEntities.SHATTERED_SENTINEL,             				
								  ShatteredSentinelModel.SHATTERED_SENTINEL,
								  ShatteredSentinelModel.getTexturedModelData(),
								  ShatteredSentinelRenderer::new),
				new EntitySpecs<>(ModEntities.VOID_MAW,             				
								  VoidMawModel.VOID_MAW,
								  VoidMawModel.getTexturedModelData(),
								  VoidMawRenderer::new),
				new EntitySpecs<>(ModEntities.VOID_HARBINGER,             				
								  VoidHarbingerModel.VOID_HARBINGER,
								  VoidHarbingerModel.getTexturedModelData(),
								  VoidHarbingerRenderer::new),
				new EntitySpecs<>(ModEntities.SHATTERED_SENTINEL_MASTER,
								  ShatteredSentinelMasterModel.SHATTERED_SENTINEL_MASTER,
								  ShatteredSentinelMasterModel.getTexturedModelData(),
								  ShatteredSentinelMasterRenderer::new),
				new EntitySpecs<>(ModEntities.WEREWOLF,             				
								  WerewolfModel.WEREWOLF,
								  WerewolfModel.getTexturedModelData(),
								  WerewolfRenderer::new),
				new EntitySpecs<>(ModEntities.WORM_OF_CORRUPTION,             				
								  WormOfCorruptionModel.WORM_OF_CORRUPTION,
								  WormOfCorruptionModel.getTexturedModelData(),
								  WormOfCorruptionRenderer::new),
				new EntitySpecs<>(ModEntities.HOLLOWED_BEAST,             				
								  HollowedBeastModel.HOLLOWED_BEAST,
								  HollowedBeastModel.getTexturedModelData(),
								  HollowedBeastRenderer::new),
				new EntitySpecs<CorruptedBlazeEntity>(ModEntities.CORRUPTED_BLAZE,
													  CorruptedBlazeModel.CORRUPTED_BLAZE,
													  CorruptedBlazeModel.createBodyLayer(),
													  CorruptedBlazeRenderer::new),
				new EntitySpecs<CorruptedCreeperEntity>(ModEntities.CORRUPTED_CREEPER,
														CorruptedCreeperModel.CORRUPTED_CREEPER,
														CorruptedCreeperModel.getTexturedModelData(),
														CorruptedCreeperRenderer::new),
				new EntitySpecs<CorruptedSpiderEntity>(ModEntities.CORRUPTED_SPIDER,
													   CorruptedSpiderModel.CORRUPTED_SPIDER,
													   CorruptedSpiderModel.createSpiderBodyLayer(),
													   CorruptedSpiderRenderer::new),
				new EntitySpecs<StaringDogEntity>(ModEntities.STARING_DOG,
												  StaringDogModel.STARING_DOG,
												  StaringDogModel.getTexturedModelData(),
												  StaringDogRenderer::new),
				new EntitySpecs<StaringCatEntity>(ModEntities.STARING_CAT,
												  StaringCatModel.STARING_CAT,
												  StaringCatModel.getTexturedModelData(),
												  StaringCatRenderer::new),
				new EntitySpecs<EyeBrightEntity>(ModEntities.EYE_BRIGHT,
												  EyeBrightModel.EYE_BRIGHT,
												  EyeBrightModel.getTexturedModelData(),
												  EyeBrightRenderer::new),
				new EntitySpecs<CorruptedWarriorEntity>(ModEntities.CORRUPTED_WARRIOR,
														CorruptedWarriorModel.CORRUPTED_WARRIOR,
														CorruptedWarriorModel.getTexturedModelData(),
														CorruptedWarriorRenderer::new),
				new EntitySpecs<VoidBoundServantEntity>(ModEntities.VOID_BOUND_SERVANT,
														VoidBoundServantModel.VOID_BOUND_SERVANT,
														VoidBoundServantModel.getTexturedModelData(),
														VoidBoundServantRenderer::new),
				new EntitySpecs<CorruptedPlayerEntity>(ModEntities.CORRUPTED_PLAYER,
														CorruptedPlayerModel.CORRUPTED_PLAYER,
														CorruptedPlayerModel.getTexturedModelData(),
													   CorruptedPlayerRenderer::new),
				new EntitySpecs<>(ModEntities.MASHA,             				
								  MashaModel.MASHA,
								  MashaModel.getTexturedModelData(),
								  MashaRenderer::new),
				new EntitySpecs<>(ModEntities.MALE_GOAT,             				
								  MaleGoatModel.MALE_GOAT,
								  MaleGoatModel.createBodyLayer(),
								  MaleGoatRenderer::new),
				new EntitySpecs<>(ModEntities.HOLLOW_KNIGHT,             				
								  HollowKnightModel.HOLLOW_KNIGHT,
								  HollowKnightModel.createBodyLayer(),
								  HollowKnightRenderer::new),
				new EntitySpecs<>(ModEntities.WATCHER,             				
								  WatcherModel.WATCHER,
								  WatcherModel.getTexturedModelData(),
								  WatcherRenderer::new),
				new EntitySpecs<>(ModEntities.VOID_TWIN,    				
								  VoidTwinModel.VOID_TWIN,
								  VoidTwinModel.getTexturedModelData(),
								  VoidTwinRenderer::new),
				new EntitySpecs<>(ModEntities.VOID_HANGMAN,    				
								  VoidHangmanModel.VOID_HANGMAN,
								  VoidHangmanModel.getTexturedModelData(),
								  VoidHangmanRenderer::new),
				new EntitySpecs<>(ModEntities.UNRAVELER,    				
								  UnravelerModel.UNRAVELER,
								  UnravelerModel.getTexturedModelData(),
								  UnravelerRenderer::new),
				new EntitySpecs<>(ModEntities.UNKNOWN_ONE,    				
								  UnknownOneModel.UNKNOWN_ONE,
								  UnknownOneModel.getTexturedModelData(),
								  UnknownOneRenderer::new),
				new EntitySpecs<>(ModEntities.OBSIDIAN_GLUTTON,    				
								  ObsidianGluttonModel.OBSIDIAN_GLUTTON,
								  ObsidianGluttonModel.getTexturedModelData(),
								  ObsidianGluttonRenderer::new),
				new EntitySpecs<>(ModEntities.MEMORY_SEEKER,    				
								  MemorySeekerModel.MEMORY_SEEKER,
								  MemorySeekerModel.getTexturedModelData(),
								  MemorySeekerRenderer::new),
				new EntitySpecs<>(ModEntities.HOVERING_INFERNO,    				
								  HoveringInfernoModel.HOVERING_INFERNO,
								  HoveringInfernoModel.getTexturedModelData(),
								  HoveringInfernoRenderer::new),
				new EntitySpecs<GloomShepherdEntity>(ModEntities.GLOOM_SHEPHERD,    				
								  GloomShepherdModel.GLOOM_SHEPHERD,
								  GloomShepherdModel.getTexturedModelData(),
								  GloomShepherdRenderer::new),
				new EntitySpecs<GhostEntity>(ModEntities.GHOST,    				
								  GhostModel.GHOST,
								  GhostModel.getTexturedModelData(),
								  GhostRenderer::new),
				new EntitySpecs<FacelessEntity>(ModEntities.FACELESS,    				
								  FacelessModel.FACELESS,
								  FacelessModel.getTexturedModelData(),
								  FacelessRenderer::new),
				new EntitySpecs<DopplerEntity>(ModEntities.DOPPLER,    				
								  DopplerModel.DOPPLER,
								  DopplerModel.getTexturedModelData(),
								  DopplerRenderer::new),
				new EntitySpecs<AscendedVindicatorEntity>(ModEntities.ASCENDED_VINDICATOR,
								  GettersHelper.getModelLayerLocation("ascended_vindicator"),
								  IllagerModel.createBodyLayer(),
								  AscendedVindicatorRenderer::new),
				new EntitySpecs<AscendedPillagerEntity>(ModEntities.ASCENDED_PILLAGER,
								  GettersHelper.getModelLayerLocation("ascended_pillager"),
								  IllagerModel.createBodyLayer(),
								  AscendedPillagerRenderer::new),
				new EntitySpecs<AscendedEvokerEntity>(ModEntities.ASCENDED_EVOKER,
								  GettersHelper.getModelLayerLocation("ascended_evoker"),
								  IllagerModel.createBodyLayer(),
								  AscendedEvokerRenderer::new),
				new EntitySpecs<AscendedIllusionerEntity>(ModEntities.ASCENDED_ILLUSIONER,
								  GettersHelper.getModelLayerLocation("ascended_illusioner"),
								  IllagerModel.createBodyLayer(),
								  AscendedIllusionerRenderer::new),
				new EntitySpecs<AscendedVexEntity>(ModEntities.ASCENDED_VEX,
								  GettersHelper.getModelLayerLocation("ascended_vex"),
								  VexModel.createBodyLayer(),
								  AscendedVexRenderer::new),
				new EntitySpecs<CorruptedSheepEntity>(ModEntities.CORRUPTED_SHEEP,
								  GettersHelper.getModelLayerLocation("corrupted_sheep"),
								  SheepModel.createBodyLayer(),
								  CorruptedSheepRenderer::new),
				new EntitySpecs<FractureEntity>(ModEntities.FRACTURE,
								  FractureModel.FRACTURE,
								  FractureModel.getTexturedModelData(),
								  FractureRenderer::new),
				new EntitySpecs<FractureLegsEntity>(ModEntities.FRACTURE_LEGS,
								  FractureLegsModel.FRACTURE_LEGS,
								  FractureLegsModel.getTexturedModelData(),
								  FractureLegsRenderer::new)
				);


	protected List<BipedEntitySpecs<? extends Entity>> bipedEntitySpecs =
		List.of(new BipedEntitySpecs<>(ModEntities.HOLLOWED_ALPHA_STEVE,
									   HollowedAlphaSteveModel.HOLLOWED_ALPHA_STEVE,
									   HollowedAlphaSteveModel.getTexturedModelData(),
									   context -> new HollowedAlphaSteveRenderer<>(
										   context,
										   new HollowedAlphaSteveModel<>(
											   context.bakeLayer(HollowedAlphaSteveModel.HOLLOWED_ALPHA_STEVE)
										   ),
										   0.5f
									   )),
				new BipedEntitySpecs<>(ModEntities.ZOMBIFIED_ALPHA_STEVE,
									   HollowedAlphaSteveModel.ZOMBIFIED_ALPHA_STEVE,
									   HollowedAlphaSteveModel.getTexturedModelData(),
									   context -> new ZombifiedAlphaSteveRenderer<>(
										   context,
										   new HollowedAlphaSteveModel<>(
											   context.bakeLayer(HollowedAlphaSteveModel.ZOMBIFIED_ALPHA_STEVE)
										   ),
										   0.5f
									   )),
				new BipedEntitySpecs<>(ModEntities.NULL,
									   HollowedAlphaSteveModel.NULL,
									   HollowedAlphaSteveModel.getTexturedModelData(),
									   context -> new NullEntityRenderer<>(
										   context,
										   new HollowedAlphaSteveModel<>(
											   context.bakeLayer(HollowedAlphaSteveModel.NULL)
										   ),
										   0.5f
									   )),
				new BipedEntitySpecs<>(ModEntities.AGGRESSIVE_NULL,
									   HumanModel.AGGRESSIVE_NULL,
									   HumanModel.getTexturedModelData(),
									   context -> new AggressiveNullRenderer<>(
										   context,
										   new HumanModel<>(
											   context.bakeLayer(HumanModel.AGGRESSIVE_NULL)
										   ),
										   0.5f
									   )),
				new BipedEntitySpecs<>(ModEntities.ENTITY303,
									   HumanModel.HEROBRINE,
									   HumanModel.getTexturedModelData(),
									   context -> new Entity303Renderer<>(
										   context,
										   new HumanModel<>(
											   context.bakeLayer(HumanModel.HEROBRINE)
										   ),
										   0.5f
									   ))
		);

	protected List<NonLivingEntitySpecs<? extends Entity>> nonLivingEntitySpecs =
		List.of(new NonLivingEntitySpecs<>(ModEntities.VOID_SPHERE,
										   VoidSphereModel.VOID_SPHERE,
										   VoidSphereModel.createBodyLayer(),
										   VoidSphereRenderer::new),
				new NonLivingEntitySpecs<>(ModEntities.SMALL_CORRUPTED_FIREBALL,
										   SmallCorruptedFireballModel.SMALL_CORRUPTED_FIREBALL,
										   SmallCorruptedFireballModel.getTexturedModelData(),
										   SmallCorruptedFireballRenderer::new),
				new NonLivingEntitySpecs<ConsumedSoulEntity>(ModEntities.CONSUMED_SOUL,
													ConsumedSoulModel.CONSUMED_SOUL,
													ConsumedSoulModel.getTexturedModelData(),
															 ConsumedSoulRenderer::new),
				new NonLivingEntitySpecs<VengefulSpiritEntity>(ModEntities.VENGEFUL_SPIRIT,
													VengefulSpiritModel.VENGEFUL_SPIRIT,
													VengefulSpiritModel.getTexturedModelData(),
													VengefulSpiritRenderer::new)
				);

	@Override
	public void onInitializeClient() {
		VoidDimension.LOGGER.info("Registering mod rendering for " + VoidDimension.MOD_ID);

		this.createLivingEntityRenders(this.entitySpecs);
		this.createBipedEntityRenders(this.bipedEntitySpecs);
		this.createEntityRenders(this.nonLivingEntitySpecs);

		ModParticleTypes.registerModParticles();

		EntityRenderers.register(ModEntities.BEDROCK_BOMB, BedrockBombRenderer::new);
		EntityRenderers.register(ModEntities.THROWN_BLOCK, ThrownBlockRenderer::new);
		EntityRenderers.register(ModEntities.VOID_LIGHTNING_BOLT, VoidLightningEntityRenderer::new);
		EntityRenderers.register(ModEntities.EYE_BRIGHT_HEAD, EyeBrightHeadRenderer::new);
		EntityRenderers.register(ModEntities.DARK_GRASP, DarkGraspRenderer::new);
	}

	protected <T extends Entity> void registerSpec(NonLivingEntitySpecs<T> spec) {
		ModelLayerRegistry.registerModelLayer(
			spec.modelLayer(), () -> spec.texturedModelData()
		);

		EntityRenderers.register(spec.entity(), spec.entityRendererFactory());
	}

	protected <T extends LivingEntity> void registerLivingSpec(EntitySpecs<T> spec) {
		ModelLayerRegistry.registerModelLayer(
			spec.modelLayer(), () -> spec.texturedModelData()
		);

		EntityRenderers.register(spec.entity(), spec.entityRendererFactory());
	}

	protected void createLivingEntityRenders(
		List<? extends EntitySpecs<? extends LivingEntity>> entitySpecs
	) {
		for (EntitySpecs<? extends LivingEntity> spec : entitySpecs) {
			this.registerLivingSpec(spec);
		}
	}

	protected void createEntityRenders(
		List<? extends NonLivingEntitySpecs<? extends Entity>> entitySpecs
	) {
		for (NonLivingEntitySpecs<? extends Entity> spec : entitySpecs) {
			this.registerSpec(spec);
		}
	}

	protected void createBipedEntityRenders(
		List<? extends BipedEntitySpecs<? extends Entity>> entitySpecs
	) {
		for (BipedEntitySpecs<? extends Entity> spec : entitySpecs) {
			this.registerBipedEntitySpec(spec);
		}
	}

	protected <T extends LivingEntity> void registerBipedEntitySpec(BipedEntitySpecs<T> specs) {
		ModelLayerRegistry.registerModelLayer(specs.modelLayer(), specs::texturedModelData);

		EntityRenderers.register(specs.entity(), specs.entityRendererFactory());
	}
}
