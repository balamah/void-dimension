package net.balamah.voiddim.custom.helpers;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class ConditionsHelper {
	public static boolean isPlayerInSurvival(LivingEntity entity) {
		if (!(entity instanceof ServerPlayer playerEntity)) {
			return true;
		}

		GameType gamemode = playerEntity.gameMode.getGameModeForPlayer();
		return gamemode == GameType.SURVIVAL || gamemode == GameType.ADVENTURE;
	}

	public static boolean isTeleportationSafe(
		Entity entity, double targetY, double x, double y, double z
	) {
		BlockPos.MutableBlockPos groundPosition = GettersHelper.getMutableCoordinate(
			entity.level(), x, y, z, false
		);
		if (groundPosition == null) {
			return false;
		}

		Block groundBlock = entity.level().getBlockState(groundPosition).getBlock();
		return !ModConstants.dangerousBlocks.contains(groundBlock) &&
			groundPosition.getY() + 1 >= targetY;
	}

	public static boolean shouldTeleportTo(Entity entity, LivingEntity target) {
		if (target == null) {
			return false;
		}

		Level world = entity.level();

		BlockPos blockPos = entity.blockPosition();
		int y = blockPos.getY();

		BlockPos underEntity = blockPos.below();
		Block blockUnderEntity = world.getBlockState(underEntity).getBlock();

		/**
		 * Blocks.AIR is included in {@link #ModConstants.dangerousBlocks} to prevent hit combos.
		 * Which makes fights with the entity better
		 */
		if (ModConstants.dangerousBlocks.contains(blockUnderEntity) || target.getY() > y ||
			target.distanceTo(entity) > 10
		) {
			return true;
		}

		for (int i = 1; i <= 10; i++) {
			int selectedY = y - i;

			BlockPos selectedPos = new BlockPos(blockPos.getX(), selectedY, blockPos.getZ());
			Block selectedBlock = GettersHelper.getBlock(entity.level(), selectedPos);

			if (!ModConstants.dangerousBlocks.contains(selectedBlock)) {
				return false;
			}
		}

		return true;
	}

	public static boolean isTargetVisible(LivingEntity attacker, LivingEntity target) {
		Vec3 from = attacker.getEyePosition();
		Vec3 to = target.getEyePosition();

		ClipContext context = new ClipContext(
				from, to, ClipContext.Block.COLLIDER,
				ClipContext.Fluid.NONE, attacker);

		HitResult result = attacker.level().clip(context);

		return result.getType() == HitResult.Type.MISS;
	}

	public static boolean isBlockReplaceable(Block block) {
		for (Block element : ModConstants.irreplaceableBlocks) {
			if (block == element) {
				return false;
			}
		}

		return true;
	}
}
