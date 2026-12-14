package net.balamah.voiddim.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.client.renderFeature.GlowFeatureRenderer;
import net.balamah.voiddim.entity.custom.AscendedEvokerEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.monster.illager.IllagerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.IllagerRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.state.EvokerRenderState;
import net.minecraft.resources.Identifier;

public class AscendedEvokerRenderer
    extends IllagerRenderer<AscendedEvokerEntity, EvokerRenderState> {

    public AscendedEvokerRenderer(final EntityRendererProvider.Context context) {
		ModelPart modelPart = context.bakeLayer(
			GettersHelper.getModelLayerLocation("ascended_evoker")
		);

        super(
            context,
            new IllagerModel<>(modelPart),
            0.5F
        );

        this.addLayer(
            new ItemInHandLayer<EvokerRenderState, IllagerModel<EvokerRenderState>>(this) {
                @Override
                public void submit(
                    final PoseStack poseStack,
                    final SubmitNodeCollector submitNodeCollector,
                    final int lightCoords,
                    final EvokerRenderState state,
                    final float yRot,
                    final float xRot
                ) {
                    if (state.isCastingSpell) {
                        super.submit(
                            poseStack,
                            submitNodeCollector,
                            lightCoords,
                            state,
                            yRot,
                            xRot
                        );
                    }
                }
            }
        );
		
		this.addLayer(
			new GlowFeatureRenderer<>(this, "textures/entity/glow/ascended_illager.png")
		);
    }

    @Override
    public EvokerRenderState createRenderState() {
        return new EvokerRenderState();
    }

    @Override
    public void extractRenderState(
        AscendedEvokerEntity entity,
        EvokerRenderState state,
        float partialTicks
    ) {
        super.extractRenderState(entity, state, partialTicks);
		state.isCastingSpell = entity.isUsingSpell() || entity.isCastingSpell();
    }

    @Override
    public Identifier getTextureLocation(EvokerRenderState state) {
        return Identifier.fromNamespaceAndPath(
			VoidDimension.MOD_ID, "textures/entity/ascended_evoker.png"
        );
    }
}
