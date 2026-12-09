package net.balamah.voiddim.entity.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.client.renderFeature.GlowFeatureRenderer;
import net.balamah.voiddim.entity.custom.AscendedVindicatorEntity;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

import com.mojang.blaze3d.vertex.PoseStack;

public class AscendedVindicatorRenderer
	extends IllagerRenderer<AscendedVindicatorEntity, IllagerRenderState>
{
	public AscendedVindicatorRenderer(EntityRendererProvider.Context context) {
		ModelLayerLocation id = GettersHelper.getModelLayerLocation("ascended_vindicator");

		super(
			context,
			new IllagerModel<>(context.bakeLayer(id)),
			0.5f
		);
		
		/*
		 * NOTE: Copied from Minecraft's code.
		 * You can't extend VindicatorRenderer, because of generics
		 */
		this.addLayer(
			new ItemInHandLayer<IllagerRenderState, IllagerModel<IllagerRenderState>>(this) {
				public void submit(
					final PoseStack poseStack,
					final SubmitNodeCollector submitNodeCollector,
					final int lightCoords,
					final IllagerRenderState state,
					final float yRot,
					final float xRot
				) {
					if (state.isAggressive) {
						super.submit(poseStack, submitNodeCollector, lightCoords, state, yRot, xRot);
					}
				}
			}
		);

		this.addLayer(
			new GlowFeatureRenderer<>(this, "textures/entity/glow/ascended_illager.png")
		);
	}

	@Override
	public Identifier getTextureLocation(IllagerRenderState state) {
		return Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/ascended_vindicator.png"
		);
	}

	@Override
	public IllagerRenderState createRenderState() {
		return new IllagerRenderState();
	}
}
