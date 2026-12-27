package net.balamah.voiddim.entity.client;

import java.time.LocalDate;
import java.time.Month;

import net.balamah.voiddim.VoidDimension;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;

@SuppressWarnings("unused")
public class FractureModel extends EntityModel<FractureRenderState> {
	public static final ModelLayerLocation FRACTURE =
		new ModelLayerLocation(Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "fracture"), "main");

	private final ModelPart root;
	private final KeyframeAnimation idleAnimation;
	private final KeyframeAnimation disassembleAnimation;
	private final KeyframeAnimation assembleAnimation;
	private final KeyframeAnimation walkAnimation;
	private final KeyframeAnimation walkApril1stAnimation;
	private final ModelPart flying_stones;
	private final ModelPart special_flying_stones;
	private final ModelPart upper_body;
	private final ModelPart body;
	private final ModelPart upper_body_decoration;
	private final ModelPart lats;
	private final ModelPart upper_body_stones;
	private final ModelPart upper_body_spikes;
	private final ModelPart head;
	private final ModelPart arms;
	private final ModelPart right_arm;
	private final ModelPart void_harbinger_horn;
	private final ModelPart right_elbow;
	private final ModelPart left_arm;
	private final ModelPart left_body_horn;
	private final ModelPart left_elbow;
	private final ModelPart pelvis;
	private final ModelPart pelvis_lower_decoration;
	private final ModelPart pelvis_upper_decoration;
	public FractureModel(ModelPart root) {
		super(root);
		this.root = root.getChild("root");
		this.flying_stones = this.root.getChild("flying_stones");
		this.special_flying_stones = this.flying_stones.getChild("special_flying_stones");
		this.upper_body = this.root.getChild("upper_body");
		this.body = this.upper_body.getChild("body");
		this.upper_body_decoration = this.body.getChild("upper_body_decoration");
		this.lats = this.upper_body_decoration.getChild("lats");
		this.upper_body_stones = this.upper_body_decoration.getChild("upper_body_stones");
		this.upper_body_spikes = this.upper_body_decoration.getChild("upper_body_spikes");
		this.head = this.upper_body.getChild("head");
		this.arms = this.upper_body.getChild("arms");
		this.right_arm = this.arms.getChild("right_arm");
		this.void_harbinger_horn = this.right_arm.getChild("void_harbinger_horn");
		this.right_elbow = this.right_arm.getChild("right_elbow");
		this.left_arm = this.arms.getChild("left_arm");
		this.left_body_horn = this.left_arm.getChild("left_body_horn");
		this.left_elbow = this.left_arm.getChild("left_elbow");
		this.pelvis = this.root.getChild("pelvis");
		this.pelvis_lower_decoration = this.pelvis.getChild("pelvis_lower_decoration");
		this.pelvis_upper_decoration = this.pelvis.getChild("pelvis_upper_decoration");

		this.idleAnimation = FractureAnimations.IDLE.bake(root);
		this.disassembleAnimation = FractureAnimations.DISASSEMBLE.bake(root);
		this.assembleAnimation = FractureAnimations.ASSEMBLE.bake(root);
		this.walkAnimation = FractureAnimations.WALK.bake(root);
		this.walkApril1stAnimation = FractureAnimations.WALK_APRIL_1ST.bake(root);
	}
	public static LayerDefinition getTexturedModelData() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition root = modelPartData.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition flying_stones = root.addOrReplaceChild("flying_stones", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, 0.0F));

		PartDefinition cube_r1 = flying_stones.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(56, 25).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5F, -8.0F, 6.25F, 0.315F, -0.7769F, -0.1298F));

		PartDefinition cube_r2 = flying_stones.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(40, 56).addBox(1.2999F, -0.0945F, 0.2823F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.25F, -8.0F, 6.25F, 0.417F, 1.1212F, 0.214F));

		PartDefinition cube_r3 = flying_stones.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(64, 19).addBox(4.0749F, 4.3426F, 1.0086F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.25F, -8.0F, 6.25F, 0.5212F, 1.3065F, 0.5562F));

		PartDefinition cube_r4 = flying_stones.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(66, 2).addBox(-1.2185F, -1.1475F, -4.9931F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.25F, -8.0F, 6.25F, 0.2211F, 0.9359F, 0.2291F));

		PartDefinition cube_r5 = flying_stones.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(36, 58).addBox(-1.5727F, -0.7903F, 0.4725F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, -8.0F, 7.25F, -0.3098F, 1.2242F, -0.23F));

		PartDefinition cube_r6 = flying_stones.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(60, 65).addBox(-4.025F, -1.2779F, -3.9714F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.25F, -8.0F, 6.25F, 0.7226F, 1.2091F, 0.5406F));

		PartDefinition cube_r7 = flying_stones.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(40, 64).addBox(2.0435F, 2.9597F, -2.6566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.25F, -8.0F, 6.25F, -0.5402F, 1.393F, -0.7405F));

		PartDefinition cube_r8 = flying_stones.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(64, 65).addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5F, -6.0F, 8.25F, 0.1273F, -0.5932F, -0.1632F));

		PartDefinition cube_r9 = flying_stones.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(64, 22).addBox(0.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -10.0F, 8.25F, 0.1745F, 0.2182F, 0.0F));

		PartDefinition cube_r10 = flying_stones.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(64, 25).addBox(0.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5F, -5.0F, 5.25F, 0.0452F, 0.2615F, 0.2299F));

		PartDefinition cube_r11 = flying_stones.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(48, 65).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 2.75F, 2.5096F, -0.5417F, -3.0766F));

		PartDefinition cube_r12 = flying_stones.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(34, 65).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 6.0F, 2.75F, -3.1113F, -0.216F, -2.9365F));

		PartDefinition cube_r13 = flying_stones.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(56, 65).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, 7.5F, -0.25F, 0.1276F, 0.5728F, 0.225F));

		PartDefinition cube_r14 = flying_stones.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(18, 64).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.75F, 6.0F, -1.5F, 0.2605F, 0.6518F, 0.0448F));

		PartDefinition special_flying_stones = flying_stones.addOrReplaceChild("special_flying_stones", CubeListBuilder.create().texOffs(56, 21).addBox(-26.75F, -8.0F, -10.25F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, -2.0F, 9.25F));

		PartDefinition cube_r15 = special_flying_stones.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(56, 17).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, 10.0F, -9.25F, 0.0F, -0.2618F, 0.4363F));

		PartDefinition cube_r16 = special_flying_stones.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(48, 24).addBox(-3.2999F, -0.0945F, -2.2823F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.25F, -3.0F, -13.0F, 2.3528F, 1.1667F, 2.2417F));

		PartDefinition cube_r17 = special_flying_stones.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(48, 17).addBox(1.2999F, -0.0945F, 0.2823F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.3528F, 1.1667F, -2.2417F));

		PartDefinition upper_body = root.addOrReplaceChild("upper_body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = upper_body.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, 1.0F, -3.0F, 16.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 23).addBox(-5.0F, 4.0F, -3.0F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -20.0F, 0.0F));

		PartDefinition upper_body_decoration = body.addOrReplaceChild("upper_body_decoration", CubeListBuilder.create(), PartPose.offset(0.0F, 22.0F, 0.0F));

		PartDefinition lats = upper_body_decoration.addOrReplaceChild("lats", CubeListBuilder.create().texOffs(12, 54).addBox(-9.0F, -2.0F, 2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(18, 54).addBox(2.0F, -2.0F, 2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -16.0F, -1.0F));

		PartDefinition upper_body_stones = upper_body_decoration.addOrReplaceChild("upper_body_stones", CubeListBuilder.create().texOffs(54, 4).addBox(-1.0F, 4.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 60).addBox(0.0F, 6.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(44, 37).addBox(-9.0F, 4.0F, 0.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 57).addBox(-8.0F, 4.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.001F))
		.texOffs(64, 54).addBox(-9.0F, 4.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 50).addBox(0.0F, 4.0F, 2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(24, 54).addBox(-1.0F, 4.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 60).addBox(-3.0F, 4.0F, 5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 40).addBox(-9.0F, 4.0F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 43).addBox(-9.0F, 4.0F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 62).addBox(-4.0F, 4.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(54, 31).addBox(-9.0F, 4.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(62, 62).addBox(-9.0F, 6.0F, 5.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(4, 65).addBox(-3.0F, 4.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(6, 61).addBox(-2.0F, 4.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -19.0F, -3.0F));

		PartDefinition upper_body_spikes = upper_body_decoration.addOrReplaceChild("upper_body_spikes", CubeListBuilder.create().texOffs(26, 61).addBox(7.0F, -24.0F, 2.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 65).addBox(6.0F, -22.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 55).addBox(-2.0F, -22.0F, 2.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 35).addBox(-3.0F, -22.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(30, 63).addBox(5.0F, -23.0F, 2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(54, 43).addBox(-8.0F, -23.0F, 1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(64, 16).addBox(-8.0F, -23.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 65).addBox(-8.0F, -22.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 11).addBox(-8.0F, -22.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(52, 63).addBox(-8.0F, -25.0F, 2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 61).addBox(-6.0F, -22.0F, 2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition head = upper_body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 9).addBox(-4.0F, -8.0F, -2.0F, 8.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(20, 40).addBox(-4.0F, -1.0F, -4.0F, 8.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(56, 29).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 61).addBox(2.0F, -4.0F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 66).addBox(-1.0F, -3.0F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 3).addBox(-3.0F, -6.0F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 61).addBox(-2.0F, -6.0F, -4.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(66, 0).addBox(2.0F, -6.0F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 50).addBox(-4.0F, -6.0F, -4.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(6, 50).addBox(3.0F, -6.0F, -4.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 39).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -20.0F, 0.0F));

		PartDefinition cube_r18 = head.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(30, 49).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.25F, -7.5F, -1.25F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r19 = head.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(28, 17).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.25F, -7.5F, 1.0F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r20 = head.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 57).addBox(-0.5F, -5.0F, 0.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -8.0F, -4.0F, -0.6545F, 0.0F, 0.0F));

		PartDefinition arms = upper_body.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, -19.0F, 0.0F));

		PartDefinition right_arm = arms.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 17).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition void_harbinger_horn = right_arm.addOrReplaceChild("void_harbinger_horn", CubeListBuilder.create().texOffs(54, 57).addBox(1.0F, 2.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(22, 61).addBox(1.0F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 54).addBox(1.0F, 2.0F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 3.0F, -2.0F));

		PartDefinition cube_r21 = void_harbinger_horn.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(60, 8).addBox(0.0F, -3.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 2.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r22 = void_harbinger_horn.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 63).addBox(0.0F, -4.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r23 = void_harbinger_horn.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(8, 65).addBox(0.0F, -3.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r24 = void_harbinger_horn.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(58, 53).addBox(0.0F, -3.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, -1.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r25 = void_harbinger_horn.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(22, 43).addBox(0.0F, -2.0F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -3.0F, -4.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r26 = void_harbinger_horn.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(44, 32).addBox(0.0F, -2.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, -3.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition right_elbow = right_arm.addOrReplaceChild("right_elbow", CubeListBuilder.create().texOffs(44, 0).addBox(-1.0F, 0.1823F, -0.7535F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.001F))
		.texOffs(40, 40).addBox(-1.0F, 5.1823F, -4.7535F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.001F))
		.texOffs(12, 65).addBox(0.0F, 5.1823F, 0.2465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F))
		.texOffs(34, 43).addBox(-1.0F, 6.1823F, -4.7535F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-1.0F, 12.0F, 0.0F, -1.0472F, 0.0F, 0.0F));

		PartDefinition left_arm = arms.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 17).addBox(0.0F, 0.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r27 = left_arm.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 43).addBox(0.0F, -0.6718F, 0.0885F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.0F, 0.5F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r28 = left_arm.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(54, 35).addBox(0.0F, -0.6718F, 0.0885F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0001F)), PartPose.offsetAndRotation(0.5F, 4.75F, -0.25F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r29 = left_arm.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(54, 39).addBox(0.0F, -1.0F, -6.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0001F)), PartPose.offsetAndRotation(0.5F, 4.5F, 2.5F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r30 = left_arm.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(24, 58).addBox(0.0F, -0.6718F, 0.0884F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0001F)), PartPose.offsetAndRotation(0.5F, 3.5F, 0.25F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r31 = left_arm.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(60, 0).addBox(0.0F, -1.0F, -5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0001F)), PartPose.offsetAndRotation(0.5F, 2.75F, 2.5F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r32 = left_arm.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(40, 47).addBox(0.0F, -1.0F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.5F, -0.75F, 0.2618F, 0.0F, 0.0F));

		PartDefinition left_body_horn = left_arm.addOrReplaceChild("left_body_horn", CubeListBuilder.create(), PartPose.offset(2.0F, 17.0F, 7.0F));

		PartDefinition left_elbow = left_arm.addOrReplaceChild("left_elbow", CubeListBuilder.create().texOffs(14, 43).addBox(-1.0F, -0.8177F, -1.2176F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(1.0F, 16.0F, 0.0F, -1.2217F, 0.0F, 0.0F));

		PartDefinition pelvis = root.addOrReplaceChild("pelvis", CubeListBuilder.create().texOffs(0, 32).addBox(-4.0F, 17.0F, -2.0F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(28, 9).addBox(-5.0F, 15.0F, -3.0F, 10.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -20.0F, 0.0F));

		PartDefinition pelvis_lower_decoration = pelvis.addOrReplaceChild("pelvis_lower_decoration", CubeListBuilder.create().texOffs(24, 32).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(22, 49).addBox(7.0F, -2.0F, 0.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.001F))
		.texOffs(50, 47).addBox(-1.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 14).addBox(-1.0F, -2.0F, 3.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 58).addBox(-1.0F, -2.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 32).addBox(3.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(14, 62).addBox(1.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 60).addBox(5.0F, -2.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 46).addBox(8.0F, -2.0F, 4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 58).addBox(7.0F, -2.0F, 5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 48).addBox(8.0F, -2.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 62).addBox(8.0F, -2.0F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(44, 64).addBox(2.0F, -2.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 19.0F, -3.0F));

		PartDefinition pelvis_upper_decoration = pelvis.addOrReplaceChild("pelvis_upper_decoration", CubeListBuilder.create().texOffs(50, 51).addBox(-1.0F, -6.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(18, 60).addBox(-1.0F, -9.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(44, 7).addBox(5.0F, -5.0F, 0.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(6, 57).addBox(7.0F, -6.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.001F))
		.texOffs(64, 52).addBox(8.0F, -5.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(58, 47).addBox(-1.0F, -5.0F, 2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(40, 52).addBox(-1.0F, -6.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 56).addBox(1.0F, -5.0F, 5.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 37).addBox(8.0F, -6.0F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 62).addBox(8.0F, -6.0F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(62, 31).addBox(3.0F, -6.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 0).addBox(7.0F, -6.0F, 4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(62, 34).addBox(8.0F, -8.0F, 5.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(64, 50).addBox(2.0F, -5.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 60).addBox(1.0F, -7.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 19.0F, -3.0F));
		return LayerDefinition.create(modelData, 128, 128);
	}
	@Override
	public void setupAnim(FractureRenderState state) {
		super.setupAnim(state);
		this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
		this.disassembleAnimation.apply(state.disassembleAnimationState, state.ageInTicks);
		this.assembleAnimation.apply(state.assembleAnimationState, state.ageInTicks);
		this.applyWalkingAnimation(state);
	}

	protected void applyWalkingAnimation(FractureRenderState state) {
		LocalDate date = state.currentDate;
		KeyframeAnimation chosenAnimation;

		if (date.getMonth() == Month.APRIL && date.getDayOfMonth() == 1) {
			chosenAnimation = this.walkApril1stAnimation;
		} else {
			chosenAnimation = this.walkAnimation;
		}

		chosenAnimation.applyWalk(
			state.walkAnimationPos, state.walkAnimationSpeed, 2f, 2.5f
		);
	}
}
