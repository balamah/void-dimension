package net.balamah.voiddim.entity.client;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.entity.custom.FractureEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

public class FractureRenderer
	extends MobRenderer<FractureEntity, FractureRenderState, FractureModel>
{
	public FractureRenderer(EntityRendererProvider.Context context) {
		super(context, new FractureModel(context.bakeLayer(FractureModel.FRACTURE)), 0.8F);
	}

	@Override
	public FractureRenderState createRenderState() {
		return new FractureRenderState();
	}

	@Override
	public Identifier getTextureLocation(FractureRenderState state) {
		return Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "textures/entity/fracture.png");
	}
}
