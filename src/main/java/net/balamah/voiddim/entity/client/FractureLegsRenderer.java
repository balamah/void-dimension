package net.balamah.voiddim.entity.client;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.entity.custom.FractureLegsEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class FractureLegsRenderer
	extends MobRenderer<FractureLegsEntity, FractureLegsRenderState, FractureLegsModel>
{
	public FractureLegsRenderer(EntityRendererProvider.Context context) {
		super(context, new FractureLegsModel(context.bakeLayer(FractureLegsModel.FRACTURE_LEGS)), 0.8F);
	}

	@Override
	public FractureLegsRenderState createRenderState() {
		return new FractureLegsRenderState();
	}

	@Override
	public Identifier getTextureLocation(FractureLegsRenderState state) {
		return Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/fracture_legs.png"
		);
	}
}
