package net.balamah.voiddim.mixin;

import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.balamah.voiddim.VoidDimension;
import net.balamah.voiddim.custom.WindService;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.server.level.ServerLevel;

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
        ResourceKey<Enchantment> key = ResourceKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, "lord_of_the_wind"));
        Holder<Enchantment> holder = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);

        int checkLevel = EnchantmentHelper.getEnchantmentLevel(holder, entity);

        if (checkLevel > 0) {
            WindService.setWindDirection(entity.getLookAngle());
            WindService.setWindSpeed(checkLevel);
            
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(
                    ParticleTypes.GUST,
                    entity.getX(),
                    entity.getY(),
                    entity.getZ(),
                    10,
                    3.0, 3.0, 3.0,
                    0.1);
            }
        }
    }
}