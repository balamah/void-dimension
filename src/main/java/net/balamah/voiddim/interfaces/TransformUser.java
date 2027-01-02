package net.balamah.voiddim.interfaces;

public interface TransformUser {
	public int getTransformCooldown();
	public int getTransformTicks();
	public void setTransformTicks(int ticks);

	/*
	 * NOTE: To make methods isDisguised() and setDisguised(boolean) useful,
	 * you need to override certain methods according to the code below:
	
	 @Override
	 public boolean isInvisible() {
		 return this.isDormant || super.isInvisible();
	 }
	
	 @Override
	 public void tick() {
		 if (this.isDisguised()) {
			 this.setDeltaMovement(Vec3.ZERO);
			 this.getNavigation().stop();
		 }
	
		 super.tick();
	 }
	 */
	public boolean isDisguised();
	public void setDisguised(boolean isDisguised);
}
