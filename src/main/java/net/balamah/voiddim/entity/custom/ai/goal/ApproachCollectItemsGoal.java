package net.balamah.voiddim.entity.custom.ai.goal;

import java.util.Comparator;
import java.util.EnumSet;

import net.balamah.voiddim.interfaces.ItemCollector;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;

public class ApproachCollectItemsGoal<T extends PathfinderMob & ItemCollector> extends Goal {
	protected final T entity;
	protected final float approachSpeed;
	protected ItemEntity targetItem;

	public ApproachCollectItemsGoal(T entity, float approachSpeed) {
		this.entity = entity;

		this.approachSpeed = approachSpeed;
		this.setFlags(EnumSet.of(Flag.MOVE));
	}

	@Override
	public boolean canUse() {
		this.targetItem = this.getNearestItemEntity();
		return this.targetItem != null;
	}

	@Override
	public boolean canContinueToUse() {
		return this.canCollect(this.targetItem)
			&& !this.isInCollectionRange(this.targetItem)
			&& !this.entity.getNavigation().isDone();
	}

	@Override
	public void stop() {
		this.entity.getNavigation().stop();
		this.targetItem = null;
	}

	@Override
	public void tick() {
		if (!this.canCollect(this.targetItem)) {
			return;
		}

		if (this.isInCollectionRange(this.targetItem)) {
			this.entity.collectItem(this.targetItem);
			return;
		}

		this.entity.getNavigation().moveTo(this.targetItem, this.approachSpeed);
	}

	protected ItemEntity getNearestItemEntity() {
		ItemEntity nearestItemEntity = this.entity.level().getEntitiesOfClass(
			ItemEntity.class, entity.getBoundingBox().inflate(10.0)
		).stream().filter(this::canCollect)
		.min(Comparator.comparingDouble(entity::distanceToSqr))
		.orElse(null);

		return nearestItemEntity;
	}

	protected boolean canCollect(ItemEntity itemEntity) {
		return itemEntity != null
			&& !itemEntity.isRemoved()
			&& !itemEntity.getItem().isEmpty()
			&& this.entity.canCollectItem(itemEntity);
	}

	protected boolean isInCollectionRange(ItemEntity itemEntity) {
		return this.entity.distanceToSqr(itemEntity) <= 2.25;
	}
}
