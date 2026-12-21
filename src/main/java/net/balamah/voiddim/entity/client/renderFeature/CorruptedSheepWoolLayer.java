package net.balamah.voiddim.entity.client.renderFeature;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.SheepWoolLayer;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.balamah.voiddim.VoidDimension;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.animal.sheep.SheepFurModel;

public class CorruptedSheepWoolLayer extends SheepWoolLayer {
	protected EntityModel<SheepRenderState> adultModel;
	protected EntityModel<SheepRenderState> babyModel;

	public CorruptedSheepWoolLayer(
		RenderLayerParent<SheepRenderState, SheepModel> renderer, EntityModelSet modelSet
	) {
		super(renderer, modelSet);
		
		this.adultModel = new SheepFurModel(modelSet.bakeLayer(ModelLayers.SHEEP_WOOL));
		this.babyModel = new SheepFurModel(modelSet.bakeLayer(ModelLayers.SHEEP_BABY_WOOL));
	}
	
	@Override
	public void submit(
		PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
		SheepRenderState state, float yRot, float xRot
	) {
		if (state.isSheared) {
			return;
		}

		Identifier location = Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/layers/corrupted_sheep_wool.png"
		);
		EntityModel<SheepRenderState> model = state.isBaby ? babyModel : adultModel;

		if (state.isInvisible && state.appearsGlowing()) {
			submitNodeCollector.submitModel(
				model,
				state,
				poseStack,
				RenderTypes.outline(location),
				lightCoords,
				LivingEntityRenderer.getOverlayCoords(state, 0.0F),
				-16777216,
				null,
				state.outlineColor
			);
		} else if (!state.isInvisible) {
			coloredCutoutModelCopyLayerRender(
				model,
				location,
				poseStack,
				submitNodeCollector,
				lightCoords,
				state,
				-1,
				state.isBaby ? 1 : 0
			);
		}
	}
}
