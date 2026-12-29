package net.balamah.voiddim.entity.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;
import net.balamah.voiddim.VoidDimension;

public class FractureLegsModel extends EntityModel<FractureLegsRenderState> {
    public static final ModelLayerLocation FRACTURE_LEGS =
		new ModelLayerLocation(Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "fracture_legs"),
							 "main");

	private final ModelPart root;
	private final ModelPart right_leg;
	private final ModelPart left_leg;

	private final KeyframeAnimation walkAnimation;

	public FractureLegsModel(ModelPart root) {
		super(root);

		this.root = root.getChild("root");
		this.right_leg = this.root.getChild("right_leg");
		this.left_leg = this.root.getChild("left_leg");

		this.walkAnimation = FractureLegsAnimations.WALK.bake(root);
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();

		PartDefinition root = modelPartData.addOrReplaceChild(
			"root",
			CubeListBuilder.create(),
			PartPose.offset(0.0F, 10.0F, 0.0F)
		);

		root.addOrReplaceChild(
			"right_leg",
			CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-1.0F, 0.0F, -1.5F, 3.0F, 14.0F, 3.0F),
			PartPose.offset(-3.0F, 0.0F, 0.0F)
		);

		root.addOrReplaceChild(
			"left_leg",
			CubeListBuilder.create()
				.texOffs(12, 0)
				.addBox(-2.0F, 0.0F, -1.5F, 3.0F, 14.0F, 3.0F),
			PartPose.offset(3.0F, 0.0F, 0.0F)
		);

		return LayerDefinition.create(modelData, 32, 32);
	}

	@Override
	public void setupAnim(FractureLegsRenderState state) {
		super.setupAnim(state);

		this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2f, 2.5f);
	}
}
