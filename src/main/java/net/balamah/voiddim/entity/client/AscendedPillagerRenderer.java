package net.balamah.voiddim.entity.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.client.renderFeature.GlowFeatureRenderer;
import net.balamah.voiddim.entity.custom.AscendedPillagerEntity;
import net.minecraft.client.renderer.entity.state.IllagerRenderState;
import net.minecraft.resources.Identifier;

public class AscendedPillagerRenderer
	extends IllagerRenderer<AscendedPillagerEntity, IllagerRenderState>
{
	public AscendedPillagerRenderer(EntityRendererProvider.Context context) {
		ModelLayerLocation id = GettersHelper.getModelLayerLocation("ascended_pillager");

		super(
			context,
			new IllagerModel<>(context.bakeLayer(id)),
			0.5f
		);
		
		this.addLayer(new ItemInHandLayer<>(this));
		this.addLayer(
			new GlowFeatureRenderer<>(this, "textures/entity/glow/ascended_illager.png")
		);
	}

	@Override
	public Identifier getTextureLocation(IllagerRenderState state) {
		return Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/ascended_pillager.png"
		);
	}

	@Override
	public IllagerRenderState createRenderState() {
		return new IllagerRenderState();
	}
}
