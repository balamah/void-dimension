package net.balamah.voiddim.entity.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class FractureAnimations {
	private static Keyframe rot(float t, float x, float y, float z) {
		return new Keyframe(t, KeyframeAnimations.degreeVec(x, y, z), AnimationChannel.Interpolations.LINEAR);
	}

	private static Keyframe pos(float t, float x, float y, float z) {
		return new Keyframe(t, KeyframeAnimations.posVec(x, y, z), AnimationChannel.Interpolations.LINEAR);
	}

	private static AnimationChannel rotation(Keyframe... keyframes) {
		return new AnimationChannel(AnimationChannel.Targets.ROTATION, keyframes);
	}

	private static AnimationChannel position(Keyframe... keyframes) {
		return new AnimationChannel(AnimationChannel.Targets.POSITION, keyframes);
	}
	public static final AnimationDefinition IDLE = AnimationDefinition.Builder.withLength(1.4167F).looping()
		.addAnimation("flying_stones", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.6667F, 0.0F, -1.05F, 0.0F),
			pos(1.3333F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("special_flying_stones", position(
			pos(0.0F, 0.0F, 1.25F, 0.0F),
			pos(0.75F, 0.0F, -0.75F, 0.0F),
			pos(1.375F, 0.0F, 1.25F, 0.0F)
		))
		.build();

	public static final AnimationDefinition DISASSEMBLE = AnimationDefinition.Builder.withLength(0.25F)
		.addAnimation("upper_body", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.1667F, -90.0F, 0.0F, 0.0F)
		))
		.addAnimation("arms", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 12.0F, 0.0F, 0.0F)
		))
		.addAnimation("flying_stones", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.1667F, -90.0F, 0.0F, 0.0F)
		))
		.addAnimation("flying_stones", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 0.0F, -13.0F, 0.0F)
		))
		.addAnimation("right_arm", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.1667F, -7.5F, 87.5F, 0.0F)
		))
		.addAnimation("right_arm", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, -18.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_elbow", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.1667F, 122.5F, 0.0F, 0.0F)
		))
		.addAnimation("right_elbow", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 2.0F, -16.0F, 0.0F)
		))
		.addAnimation("void_harbinger_horn", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 1.0F, -15.0F, 2.0F)
		))
		.addAnimation("left_arm", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.1667F, 0.0F, 90.0F, 0.0F)
		))
		.addAnimation("left_elbow", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 0.0F, 0.0F, -9.0F)
		))
		.addAnimation("special_flying_stones", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.1667F, 0.0F, 0.0F, 2.0F)
		))
		.build();

	public static final AnimationDefinition ASSEMBLE = AnimationDefinition.Builder.withLength(0.375F)
		.addAnimation("upper_body", rotation(
			rot(0.0F, -90.0F, 0.0F, 0.0F),
			rot(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("arms", position(
			pos(0.0F, 12.0F, 0.0F, 0.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("flying_stones", rotation(
			rot(0.0F, -90.0F, 0.0F, 0.0F),
			rot(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("flying_stones", position(
			pos(0.0F, 0.0F, -13.0F, 0.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_arm", rotation(
			rot(0.0F, -7.5F, 87.5F, 0.0F),
			rot(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_arm", position(
			pos(0.0F, -18.0F, 0.0F, 0.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_elbow", rotation(
			rot(0.0F, 122.5F, 0.0F, 0.0F),
			rot(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_elbow", position(
			pos(0.0F, 2.0F, -16.0F, 0.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("void_harbinger_horn", position(
			pos(0.0F, 1.0F, -15.0F, 2.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("left_arm", rotation(
			rot(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("left_elbow", position(
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("special_flying_stones", position(
			pos(0.0F, 0.0F, 0.0F, 2.0F),
			pos(0.2917F, 0.0F, 0.0F, 0.0F)
		))
		.build();

	public static final AnimationDefinition WALK = AnimationDefinition.Builder.withLength(1.125F).looping()
		.addAnimation("pelvis", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.4583F, 5.0F, 0.0F, 0.0F),
			rot(0.5833F, -25.0F, 0.0F, 0.0F),
			rot(0.7083F, -25.0F, 0.0F, 0.0F),
			rot(0.7917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("pelvis", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("arms", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -75.0F, 0.0F, 0.0F),
			rot(0.2917F, -75.0F, 0.0F, 0.0F),
			rot(0.5F, -7.5F, 0.0F, 0.0F),
			rot(0.625F, 37.5F, 0.0F, 0.0F),
			rot(0.875F, 47.5F, 0.0F, 0.0F),
			rot(0.9583F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("head", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.2917F, 15.0F, 0.0F, 0.0F),
			rot(0.5F, -15.0F, 0.0F, 0.0F),
			rot(0.625F, -50.0F, 0.0F, 0.0F),
			rot(0.8333F, -60.0F, 0.0F, 0.0F),
			rot(1.0F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("body", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.4583F, 10.0F, 0.0F, 0.0F),
			rot(0.5833F, -27.5F, 0.0F, 0.0F),
			rot(0.7083F, -27.5F, 0.0F, 0.0F),
			rot(0.7917F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("right_arm", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.2917F, -7.5F, 0.0F, 0.0F)
		))
		.addAnimation("right_elbow", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -20.0F, 0.0F, 0.0F),
			rot(0.2917F, -20.0F, 0.0F, 0.0F),
			rot(0.5F, 35.0F, 0.0F, 0.0F),
			rot(0.9167F, 22.5F, 0.0F, 0.0F),
			rot(0.9583F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("left_arm", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.2917F, -7.5F, 0.0F, 0.0F),
			rot(0.9167F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("left_elbow", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -25.0F, 0.0F, 0.0F),
			rot(0.2917F, -25.0F, 0.0F, 0.0F),
			rot(0.5F, 50.0F, 0.0F, 0.0F),
			rot(0.9167F, 42.5F, 0.0F, 0.0F),
			rot(0.9583F, 0.0F, 0.0F, 0.0F)
		))
		.build();

	public static final AnimationDefinition WALK_APRIL_1ST = AnimationDefinition.Builder.withLength(1.0F).looping()
		.addAnimation("pelvis", position(
			pos(0.0F, 0.0F, 0.0F, 0.0F),
			pos(0.25F, 0.0F, 0.0F, 0.5F),
			pos(0.375F, 0.0F, 0.0F, -5.25F),
			pos(0.5F, 0.0F, 0.0F, 0.0F),
			pos(0.5417F, 0.0F, 0.0F, 5.25F),
			pos(0.6667F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("arms", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -47.5F, 0.0F, 0.0F),
			rot(0.375F, 25.0F, 0.0F, 0.0F),
			rot(0.4583F, 37.5F, 0.0F, 0.0F),
			rot(0.5417F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("head", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -27.5F, 0.0F, 0.0F),
			rot(0.3333F, 25.0F, 0.0F, 0.0F),
			rot(0.5417F, 0.0F, 0.0F, 0.0F)
		))
		.addAnimation("body", rotation(
			rot(0.0F, 0.0F, 0.0F, 0.0F),
			rot(0.25F, -0.83F, 0.0F, 0.0F),
			rot(0.375F, -20.0F, 0.0F, 0.0F),
			rot(0.5F, 20.0F, 0.0F, 0.0F),
			rot(0.6667F, 0.0F, 0.0F, 0.0F)
		))
		.build();
}