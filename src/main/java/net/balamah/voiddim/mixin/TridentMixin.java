package net.balamah.voiddim.mixin;

import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.WindService;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

@Mixin(TridentItem.class)
public class TridentMixin {
    @Inject(method = "releaseUsing", at = @At("HEAD"), cancellable = true)
    public void enchantmentInject(
        final ItemStack itemStack,
        final Level level,
        final LivingEntity entity,
        final int remainingTime,
        CallbackInfoReturnable<InteractionResult> cir
    ) {
        ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "lord-of-the-wind"));
        Holder<Enchantment> holder = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);

        int checkLevel = EnchantmentHelper.getEnchantmentLevel(holder, entity);

        if (checkLevel > 0) {
            WindService.setWindDirection(entity.getLookAngle());
            WindService.setWindSpeed(checkLevel);
        }
    }
}