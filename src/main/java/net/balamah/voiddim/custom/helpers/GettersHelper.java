package net.balamah.voiddim.custom.helpers;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.balamah.voiddim.VoidDimension;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GettersHelper {
	public static Direction getHorizontalFacing(Entity entity) {
		float yaw = entity.getYRot() % 360;
		if (yaw < 0) yaw += 360;

		if (yaw >= 135 && yaw < 225) return Direction.NORTH;
		if (yaw >= 45 && yaw < 135) return Direction.WEST;
		if (yaw >= 225 && yaw < 315) return Direction.EAST;

		return Direction.SOUTH;
	}

	public static ServerBossEvent getBossBar(Component text, BossBarColor color) {
		return new ServerBossEvent(
			UUID.randomUUID(), text, color, BossEvent.BossBarOverlay.PROGRESS
		);
	}

	public static BlockPos getBlockPosUnderEntity(Entity entity, int iteration) {
		int j = Mth.floor(entity.getX() + (iteration % 2 * 2 - 1) * 0.25F);
		int k = Mth.floor(entity.getY()) - 1;
		int l = Mth.floor(entity.getZ() + (iteration / 2 % 2 * 2 - 1) * 0.25F);

		return new BlockPos(j, k, l);
	}

	public static Block getBlock(Level world, BlockPos blockPos) {
		return world.getBlockState(blockPos).getBlock();
	}

	public static Block getBlock(Level world, int x, int y, int z) {
		BlockPos blockPos = new BlockPos(x, y, z);

		return world.getBlockState(blockPos).getBlock();
	}

	// TODO: Fix air block obtaining
	public static BlockPos getRandomBlockRightOf(Entity entity, int distance, int range) {
		Level world = entity.level();
		Direction facing = entity.getDirection();

		Direction right = switch (facing) {
			case NORTH -> Direction.EAST;
			case EAST -> Direction.SOUTH;
			case SOUTH -> Direction.WEST;
			case WEST -> Direction.NORTH;
			default -> Direction.EAST;
		};

		BlockPos base = entity.blockPosition();

		RandomSource random = entity.level().getRandom();
		int dx = right.getStepX() * distance + random.nextIntBetweenInclusive(-range, range);
		int dz = right.getStepZ() * distance + random.nextIntBetweenInclusive(-range, range);

		BlockPos.MutableBlockPos mutable = getMutableCoordinate(world, dx, dx, dz, false);
		BlockState blockStateMutable = world.getBlockState(mutable);
		if (!blockStateMutable.is(BlockTags.BLOCKS_MOTION)) {
			return base.offset(dx, 0, dz);
		}

		return mutable;
	}

	public static @Nullable BlockPos.MutableBlockPos getMutableCoordinate(
		Level world, double x, double y, double z, boolean ignoreLimitPredicate
	) {
		BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(x, y, z);
		double startingCoordinate = mutable.getY();

		while (mutable.getY() > world.getMinY() &&
			   !world.getBlockState(mutable).is(BlockTags.BLOCKS_MOTION)
		) {
			double heightDifference = startingCoordinate - mutable.getY();

			if (heightDifference < 30 || ignoreLimitPredicate) {
				mutable.move(Direction.DOWN);
			} else {
				return null;
			}
		}

		return mutable;
	}

	public static @Nullable BlockPos.MutableBlockPos getMutableCoordinateUP(
		Level world, double x, double y, double z
	) {
		BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(x, y - 1, z);

		int maxY = Math.min(world.getMaxY(), mutable.getY() + 30);

		while (mutable.getY() < maxY) {
			if (world.getBlockState(mutable).is(BlockTags.BLOCKS_MOTION)) {
				return mutable;
			}

			mutable.move(Direction.UP);
		}

		return null;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static Goal getTargetGoal(Mob entity, Class<?> entityTarget) {
		return new NearestAttackableTargetGoal(
			entity, entityTarget, 10, true, false,
			(target, world) -> Math.abs(target.getY() - target.getY()) <= 25.0
		);
	}

	/**
	 * @param potionType {Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION}
	 * @param potionId an id from an attribute in ModPotions
	 */
	public static ItemStack getPotionItemStack(Item potionType, String potionId) {
		ResourceKey<Potion> potionRegistryKey = ResourceKey.create(
			Registries.POTION, Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, potionId)
		);

		return PotionContents.createItemStack(
			potionType, BuiltInRegistries.POTION.getOrThrow(potionRegistryKey)
		);
	}

	public static List<ItemStack> getInventoryArray(Inventory inventory) {
		List<ItemStack> itemArray = List.of();

		for (int i = 0; i < inventory.getContainerSize(); i++) {
			itemArray.add(inventory.getItem(i));
		}

		return itemArray;
	}

	public static ModelLayerLocation getModelLayerLocation(String name) {
		return new ModelLayerLocation(
			Identifier.fromNamespaceAndPath(VoidDimension.MOD_ID, name), "main"
		);
	}
	
	public static <T extends Entity> T getEntityToFollow(
		Level world,
		Entity entity,
		Class<T> targetClass,
		double radius
	) {
		List<T> entities = world.getEntitiesOfClass(
			targetClass,
			entity.getBoundingBox().inflate(radius),
			target -> target != entity && target.isAlive()
		);

		return entities.stream()
			.min(Comparator.comparingDouble(entity::distanceToSqr))
			.orElse(null);
	}
	
	public static <T extends Entity> boolean isEntityNearby(
		Level world, Vec3 position, double radius, Class<T> crushClass
	) {
		AABB box = new AABB(
			position.x - radius, position.y - radius, position.z - radius,
			position.x + radius, position.y + radius, position.z + radius
		);

		List<T> entities = world.getEntitiesOfClass(crushClass, box, entity -> entity.isAlive());

		return !entities.isEmpty();
	}
}
