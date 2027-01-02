package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.base.SlowMovementGoal;
import net.balamah.voiddim.entity.custom.base.ModHostileEntity;
import net.balamah.voiddim.interfaces.TransformUser;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;

public class TransformGoal<T extends ModHostileEntity & TransformUser>
	extends SlowMovementGoal<T>
{
	protected final int particlesStartTick;
	protected final int particlesEndTick;
	protected final int animationEndTick;
	protected final SoundEvent transformationSound;
	protected final EntityType<?>[] transformationOptions;

	protected Entity disguiseEntity;
		
	public TransformGoal(
		T entity,
		int particlesStartTick, int particlesEndTick, int animationEndTick,
		SoundEvent transformationSound, EntityType<?>[] transformationOptions
	) {
		super(entity);

		this.particlesStartTick = particlesStartTick;
		this.particlesEndTick = particlesEndTick;
		this.animationEndTick = animationEndTick;
		this.transformationSound = transformationSound;
		this.transformationOptions = transformationOptions;
	}

	@Override
	public boolean canUse() {
		return this.entity.getTarget() != null && this.entity.getTransformTicks() == 0;
	}

	@Override
	public boolean canContinueToUse() {
		return this.disguiseEntity != null && this.disguiseEntity.isAlive();
	}

	@Override
	public void start() {
		super.start();

		this.sendEntityStatus(ModEntityStatuses.TRANSFORM);
		this.entity.playSound(this.transformationSound);
		this.addSpeedModifier();
	}

	@Override
	public void stop() {
		int x = (int) this.disguiseEntity.getX();
		int y = (int) this.disguiseEntity.getY();
		int z = (int) this.disguiseEntity.getZ();
		
		this.entity.teleportTo(x, y, z);
		this.entity.setDisguised(false);
		this.removeSpeedModifier();
	}

	@Override
	public void tick() {
		super.tick();

		if (this.tick > particlesStartTick && this.tick < this.particlesEndTick) {
			this.summonParticles();
		}

		if (this.tick == this.animationEndTick) {
			this.disguise();
		}
	}

	protected void summonParticles() {
		// TODO: Summon particles here
	}

	protected void disguise() {
		this.entity.setDisguised(true);

		int x = (int) this.entity.getX();
		int y = (int) this.entity.getY();
		int z = (int) this.entity.getZ();
		
		EntityType<?> chosenEntityType = this.getRandomEntityType();
		BlockPos spawnPosition = new BlockPos(x, y, z);
		ServerLevel level = (ServerLevel) this.entity.level();

		chosenEntityType.spawn(level, spawnPosition, EntitySpawnReason.CONVERSION);
	}

	protected EntityType<?> getRandomEntityType() {
		RandomSource random = this.entity.getRandom();
		int randomIndex = random.nextInt(transformationOptions.length);

		return this.transformationOptions[randomIndex];
	}
}
