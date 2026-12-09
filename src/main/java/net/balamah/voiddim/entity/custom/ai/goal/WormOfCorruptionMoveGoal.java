package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.entity.custom.ai.goal.base.OneShotDamageGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.StationaryAttackUser;
import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.custom.helpers.*;
import net.balamah.voiddim.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import java.util.ArrayList;

public class WormOfCorruptionMoveGoal<T extends CorruptedHostileEntity & StationaryAttackUser>
	extends OneShotDamageGoal<T>
{
	protected final int maxAttackCountBeforeMoving;

	protected final RandomSource random = RandomSource.create();

	protected ArrayList<Byte> sentStatuses = new ArrayList<Byte>();
	protected double teleportX, teleportY, teleportZ;
	protected int cooldown;

	public WormOfCorruptionMoveGoal(
		T entity, int maxAttackCountBeforeMoving
	) {
		super(entity);

		this.maxAttackCountBeforeMoving = maxAttackCountBeforeMoving;
	}

	@Override
	public boolean canUse() {
		LivingEntity target = this.entity.getTarget();

		if (target == null) return false;

		BlockPos blockPos = this.entity.blockPosition().below();
		Block block = GettersHelper.getBlock(this.entity.level(), blockPos);

		return this.entity.distanceTo(target) > 1 &&
			   this.entity.attackCount == this.maxAttackCountBeforeMoving &&
			   ConditionsHelper.isBlockReplaceable(block)
			   ;
	}

	@Override
	public void start() {
		super.start();

		LivingEntity target = this.entity.getTarget();

		this.entity.setPermanentlyInvulnerable(true);
		this.entity.setStopAttacks(true);
		this.setCoordinates(target);
		this.sendEntityStatus(ModEntityStatuses.WORM_OF_CORRUPTION_DIG_DOWN);
	}

	@Override
	public void tick() {
		super.tick();

		Level world = this.entity.level();

		if (!(world instanceof ServerLevel serverWorld)) {
			return;
		}

		if (this.tick == 5) {
			world.playSound(
				null, this.teleportX, this.teleportY, this.teleportZ,
				ModSounds.WORM_OF_CORRUPTION_DIG_DOWN, SoundSource.AMBIENT,
				2.0F, 1.0F
			);
		}

		if (this.tick == 15) {
			this.entity.randomTeleport(
				this.teleportX, this.teleportY, this.teleportZ, true,
				BlockTags.ENTITIES_CAN_TELEPORT_TO
			);
			this.entity.setPermanentlyInvulnerable(false);

			this.entity.makeSound(ModSounds.WORM_OF_CORRUPTION_DIG_UP);
			this.sendEntityStatus(ModEntityStatuses.WORM_OF_CORRUPTION_DIG_DOWN_STOP);

			this.addModifier(this.attributeInstance, this.attributeId, this.attributeModifier);
		}
	}

	@Override
	public void stop() {
		super.stop();

		this.sentStatuses.clear();
		this.sendEntityStatus(ModEntityStatuses.WORM_OF_CORRUPTION_DIG_DOWN_STOP);
		this.sendEntityStatus(ModEntityStatuses.WORM_OF_CORRUPTION_DIG_UP);
		this.entity.setStopAttacks(false);
		this.entity.setPermanentlyInvulnerable(false);
		this.removeModifier(this.attributeInstance, this.attributeModifier);

		this.entity.attackCount = 0;
	}

	@Override
	public boolean canContinueToUse() {
		return this.entity.getTarget() != null && this.tick <= 16;
	}

	@Override
	protected void sendEntityStatus(byte status) {
		if (this.sentStatuses.contains(status)) {
			return;
		}

		this.world.broadcastEntityEvent(this.entity, status);

		this.sentStatuses.add(status);
	}

	protected void setCoordinates(LivingEntity target) {
		this.teleportX = target.getX();
		this.teleportY = target.getY();
		this.teleportZ = target.getZ();
	}
}
