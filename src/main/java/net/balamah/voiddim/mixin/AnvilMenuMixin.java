package net.balamah.voiddim.mixin;

import net.balamah.voiddim.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {
	@Shadow @Final private DataSlot cost;

	@Inject(method = "createResult", at = @At("TAIL"))
	private void reduceVoidGearRepairCost(CallbackInfo ci) {
		AnvilMenu anvilMenu = (AnvilMenu)(Object)this;
		ItemStack input = anvilMenu.getSlot(0).getItem();
		ItemStack addition = anvilMenu.getSlot(1).getItem();
		ItemStack result = anvilMenu.getSlot(2).getItem();

		if (!input.isDamageableItem()
				|| !input.isValidRepairItem(new ItemStack(ModItems.VOID_INGOT))
				|| result.isEmpty()
				|| result.getDamageValue() >= input.getDamageValue()
		) {
			return;
		}

		this.cost.set(
			Math.max(
				1,
				this.cost.get()
					- input.getOrDefault(DataComponents.REPAIR_COST, 0)
					- addition.getOrDefault(DataComponents.REPAIR_COST, 0)
			)
		);
		result.set(DataComponents.REPAIR_COST, 0);
	}
}
