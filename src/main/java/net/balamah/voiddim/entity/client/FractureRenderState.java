package net.balamah.voiddim.entity.client;

import java.time.LocalDate;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class FractureRenderState extends LivingEntityRenderState {
	public final AnimationState idleAnimationState = new AnimationState();
	public final AnimationState disassembleAnimationState = new AnimationState();
	public final AnimationState assembleAnimationState = new AnimationState();
	public final AnimationState walkAnimationState = new AnimationState();
	public final AnimationState walkApril1stAnimationState = new AnimationState();
	public LocalDate currentDate;
}
