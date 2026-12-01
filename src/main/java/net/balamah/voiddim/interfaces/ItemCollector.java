package net.balamah.voiddim.interfaces;

import net.minecraft.world.entity.item.ItemEntity;

public interface ItemCollector {
	public boolean canCollectItem(ItemEntity itemEntity);

	public void collectItem(ItemEntity itemEntity);
}
