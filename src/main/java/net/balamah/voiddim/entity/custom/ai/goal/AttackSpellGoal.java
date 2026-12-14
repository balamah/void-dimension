package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.entity.custom.ai.goal.base.SpellcastGoal;
import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;
import net.minecraft.world.entity.projectile.EvokerFangs;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

// A crutch just to override a couple of methods
public class AttackSpellGoal<T extends SpellcasterIllager & AscendedIllagerSpellcaster>
	extends SpellcastGoal<T>
{
	public AttackSpellGoal(T entity) {
		super(entity);
	}

	@Override
	protected int getCastingTime() {
		return 40;
	}

	@Override
	protected int getCastingInterval() {
		return 100;
	}

	@Override
	protected void performSpellCasting() {
		LivingEntity target = this.entity.getTarget();
		double minY = Math.min(target.getY(), this.entity.getY());
		double maxY = Math.max(target.getY(), this.entity.getY()) + 1.0;
		float angleTowardsTarget = (float)Mth.atan2(target.getZ() - this.entity.getZ(), target.getX() - this.entity.getX());
		if (this.entity.distanceToSqr(target) < 9.0) {
			for (int i = 0; i < 5; i++) {
				float angle = angleTowardsTarget + i * (float) Math.PI * 0.4F;
				this.createSpellEntity(this.entity.getX() + Mth.cos(angle) * 1.5, this.entity.getZ() + Mth.sin(angle) * 1.5, minY, maxY, angle, 0);
			}

			for (int i = 0; i < 8; i++) {
				float angle = angleTowardsTarget + i * (float) Math.PI * 2.0F / 8.0F + (float) (Math.PI * 2.0 / 5.0);
				this.createSpellEntity(this.entity.getX() + Mth.cos(angle) * 2.5, this.entity.getZ() + Mth.sin(angle) * 2.5, minY, maxY, angle, 3);
			}
		} else {
			for (int i = 0; i < 16; i++) {
				double reach = 1.25 * (i + 1);
				int spellSpeed = 1 * i;
				this.createSpellEntity(
					this.entity.getX() + Mth.cos(angleTowardsTarget) * reach,
					this.entity.getZ() + Mth.sin(angleTowardsTarget) * reach,
					minY,
					maxY,
					angleTowardsTarget,
					spellSpeed
				);
			}
		}
	}

	private void createSpellEntity(
		final double x, final double z, final double minY, final double maxY, final float angle,
		final int delayTicks
	) {
		BlockPos pos = BlockPos.containing(x, maxY, z);
		boolean success = false;
		double topOffset = 0.0;

		do {
			BlockPos below = pos.below();
			BlockState belowState = this.entity.level().getBlockState(below);
			if (belowState.isFaceSturdy(this.entity.level(), below, Direction.UP)) {
				if (!this.entity.level().isEmptyBlock(pos)) {
					BlockState blockState = this.entity.level().getBlockState(pos);
					VoxelShape shape = blockState.getCollisionShape(this.entity.level(), pos);
					if (!shape.isEmpty()) {
						topOffset = shape.max(Direction.Axis.Y);
					}
				}

				success = true;
				break;
			}

			pos = pos.below();
		} while (pos.getY() >= Mth.floor(minY) - 1);

		if (success) {
			this.entity.level().addFreshEntity(new EvokerFangs(this.entity.level(), x, pos.getY() + topOffset, z, angle, delayTicks, this.entity));
			this.entity.level().gameEvent(GameEvent.ENTITY_PLACE, new Vec3(x, pos.getY() + topOffset, z), GameEvent.Context.of(this.entity));
		}
	}

	@Override
	protected SoundEvent getSpellPrepareSound() {
		return SoundEvents.EVOKER_PREPARE_ATTACK;
	}

	@Override
	protected IllagerSpell getSpell() {
		return IllagerSpell.FANGS;
	}
}
