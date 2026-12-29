package net.balamah.voiddim.entity.client;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class FractureLegsAnimations {
	private static Keyframe rotation(float time, float x, float y, float z) {
		return new Keyframe(time, KeyframeAnimations.degreeVec(x, y, z), AnimationChannel.Interpolations.LINEAR);
	}

	public static final AnimationDefinition WALK = AnimationDefinition.Builder.withLength(0.6667F).looping()
		.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
			rotation(0.0F, -42.0F, 0.0F, 0.0F),
			rotation(0.3333F, 42.0F, 0.0F, 0.0F),
			rotation(0.6667F, -42.0F, 0.0F, 0.0F)))
		.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
			rotation(0.0F, 42.0F, 0.0F, 0.0F),
			rotation(0.3333F, -42.0F, 0.0F, 0.0F),
			rotation(0.6667F, 42.0F, 0.0F, 0.0F)))
		.build();
}
