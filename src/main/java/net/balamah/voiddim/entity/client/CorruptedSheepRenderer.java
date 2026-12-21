package net.balamah.voiddim.entity.client;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.client.renderFeature.GlowFeatureRenderer;
import net.balamah.voiddim.entity.client.renderFeature.CorruptedSheepWoolLayer;
import net.balamah.voiddim.entity.custom.CorruptedSheepEntity;
import net.minecraft.client.model.animal.sheep.SheepModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.Identifier;

public class CorruptedSheepRenderer
	extends MobRenderer<CorruptedSheepEntity, SheepRenderState, SheepModel>
{
	public CorruptedSheepRenderer(final EntityRendererProvider.Context context) {
		ModelPart modelPart = context.bakeLayer(
			GettersHelper.getModelLayerLocation("corrupted_sheep")
		);

		super(context, new SheepModel(modelPart), 0.7F);

		this.addLayer(new GlowFeatureRenderer<>(this, "textures/entity/glow/corrupted_sheep.png"));
		this.addLayer(new CorruptedSheepWoolLayer(this, context.getModelSet()));
	}

	public Identifier getTextureLocation(final SheepRenderState state) {
		return Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/corrupted_sheep.png"
		);
	}

	public SheepRenderState createRenderState() {
		return new SheepRenderState();
	}
}
