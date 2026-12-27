package net.balamah.voiddim.custom.trading;

import java.util.Optional;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

public class BookMerchantOffer extends MerchantOffer {
	private final BookItemCost baseCostA;
	private final Optional<BookItemCost> costB;

	public BookMerchantOffer(
		final BookItemCost baseCostA,
		final Optional<BookItemCost> costB,
		final ItemStack result,
		final int uses,
		final int maxUses,
		final int xp,
		final float priceMultiplier
	) {
		super(
			toItemCost(baseCostA),
			costB.map(BookMerchantOffer::toItemCost),
			result,
			uses,
			maxUses,
			xp,
			priceMultiplier
		);
		this.baseCostA = baseCostA;
		this.costB = costB;
	}

	@Override
	public boolean satisfiedBy(final ItemStack offeredA, final ItemStack offeredB) {
		if (!this.baseCostA.test(offeredA) || offeredA.getCount() < this.getCostA().getCount()) {
			return false;
		}

		if (this.costB.isPresent()) {
			BookItemCost secondCost = this.costB.get();
			return secondCost.test(offeredB) && offeredB.getCount() >= secondCost.count();
		}

		return offeredB.isEmpty();
	}

	@Override
	public ItemStack getCostB() {
		return this.costB.map(BookItemCost::itemStack).orElse(ItemStack.EMPTY).copy();
	}

	private static ItemCost toItemCost(final BookItemCost cost) {
		return new ItemCost(cost.item(), cost.count(), cost.components(), cost.itemStack());
	}
}
