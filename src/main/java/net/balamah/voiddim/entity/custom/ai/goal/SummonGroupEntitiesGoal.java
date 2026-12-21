package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SummonGroupEntitiesGoal<E extends CorruptedHostileEntity, T extends Entity>
	extends SummonEntitiesGoal<E, T>
{
	protected final int entitiesCount;
	protected final SoundEvent summonSound;

	public SummonGroupEntitiesGoal(
		E entity, Class<T> entityClass, EntityType<T> entityType,
		int minTargetDistance, int summonPreparationTick, int summonTick,
		int entitiesCount, SoundEvent summonSound
	) {
		super(
			entity, entityClass, entityType, minTargetDistance, summonPreparationTick, summonTick
		);

		this.entitiesCount = entitiesCount;
		this.summonSound = summonSound;
	}

	@Override
	public void start() {
		super.start();

		this.entity.playSound(this.summonSound);
	}

	@Override
	protected void spawnEntities(Level defaultWorld) {
		if (!(defaultWorld instanceof ServerLevel world)) {
			return;
		}

		int x = (int) this.entity.getX();
		int y = (int) this.entity.getY();
		int z = (int) this.entity.getZ();
		int xspawn, yspawn, zspawn;

		for (int i = 0; i < this.entitiesCount; i++) {
			T entityForSummoning = this.getEntitySummoning(world, x, y, z);

			xspawn = x + this.getCoordinateOffset(5);
			zspawn = z + this.getCoordinateOffset(5);

			BlockPos.MutableBlockPos mutableCoordinate = GettersHelper.getMutableCoordinateUP(
				world, xspawn, y, zspawn
			);

			if (entityForSummoning == null || mutableCoordinate == null) {
				continue;
			}

			yspawn = mutableCoordinate.getY() + 1;

			entityForSummoning.setPos(xspawn, yspawn, zspawn);
			world.addFreshEntity(entityForSummoning);
		}

		this.tick = -100;
	}

	protected int getCoordinateOffset(int offset) {
		return this.entity.getRandom().nextInt(offset);
	}
}
