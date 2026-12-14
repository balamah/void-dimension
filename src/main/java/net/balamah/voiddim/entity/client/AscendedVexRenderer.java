package net.balamah.voiddim.entity.client;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.custom.AscendedVexEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.vex.VexModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.entity.state.VexRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

public class AscendedVexRenderer extends MobRenderer<AscendedVexEntity, VexRenderState, VexModel> {
	public AscendedVexRenderer(final EntityRendererProvider.Context context) {
		ModelLayerLocation modelLayer = GettersHelper.getModelLayerLocation("ascended_vex");
		super(
			context,
			new VexModel(context.bakeLayer(modelLayer)),
			0.3F
		);

		this.addLayer(new ItemInHandLayer<>(this));
	}

	@Override
	public Identifier getTextureLocation(final VexRenderState state) {
		Identifier vexTextureIdentifier = this.getTextureLocation(
			"textures/entity/ascended_vex.png"
		);

		Identifier vexChargingTextureIdentifier = this.getTextureLocation(
			"textures/entity/ascended_vex_charging.png"
		);

		return (state.isCharging) ? vexChargingTextureIdentifier : vexTextureIdentifier;
	}

	@Override
	public VexRenderState createRenderState() {
		return new VexRenderState();
	}

	@Override
	public void extractRenderState(
		final AscendedVexEntity entity, final VexRenderState state, final float partialTicks
	) {
		super.extractRenderState(entity, state, partialTicks);

		ArmedEntityRenderState.extractArmedEntityRenderState(
			entity, state, this.itemModelResolver, partialTicks
		);

		state.isCharging = entity.isCharging();
	}

	@Override
	protected int getBlockLightLevel(
		final AscendedVexEntity entity, final BlockPos blockPos
	) {
		return 0;
	}

	protected Identifier getTextureLocation(String name) {
		return Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, name);
	}
}
