package net.balamah.voiddim.entity.custom;

import java.util.Arrays;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.ai.goal.ApproachCollectItemsGoal;
import net.balamah.voiddim.entity.custom.ai.goal.ModNearestEntityTargetGoal;
import net.balamah.voiddim.entity.custom.ai.goal.NearestPlayerTargetGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.ItemCollector;
import net.balamah.voiddim.item.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.npc.InventoryCarrier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;

public class ObsidianGluttonEntity extends CorruptedHostileEntity
	implements ItemCollector, InventoryCarrier
{
	public final AnimationState attack1AnimationState = new AnimationState();
	public final AnimationState attack2AnimationState = new AnimationState();

	protected final SimpleContainer inventory = new SimpleContainer(18);

	protected final Item[] defenseBypassingItems = {
		Items.DIAMOND_PICKAXE, Items.NETHERITE_PICKAXE, ModItems.VOID_PICKAXE
	};

	protected final AnimationState[] attackAnimations = { 
		attack1AnimationState, attack2AnimationState
	};

	private static final EntityDataAccessor<Float> DATA_SIZE =
		SynchedEntityData.defineId(ObsidianGluttonEntity.class, EntityDataSerializers.FLOAT);

	public ObsidianGluttonEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public SimpleContainer getInventory() {
		return this.inventory;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 32)
			.add(Attributes.MOVEMENT_SPEED, 0.37F)
			.add(Attributes.ATTACK_DAMAGE, 1.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 25);
	}

	@Override
	public boolean canCollectItem(ItemEntity itemEntity) {
		return !itemEntity.hasPickUpDelay() && this.inventory.canAddItem(itemEntity.getItem()) &&
			!itemEntity.getItem().is(ItemTags.PICKAXES);
	}

	@Override
	public void collectItem(ItemEntity itemEntity) {
		if (!(this.level() instanceof ServerLevel) || !this.canCollectItem(itemEntity)) {
			return;
		}

		ItemStack stack = itemEntity.getItem();
		ItemStack remainder = inventory.addItem(stack.copy());
		int collectedCount = stack.getCount() - remainder.getCount();

		if (collectedCount > 0) {
			this.onItemPickup(itemEntity);
			this.take(itemEntity, collectedCount);
		}

		if (remainder.isEmpty()) {
			itemEntity.discard();
		} else {
			itemEntity.setItem(remainder);
		}

		this.updateSize();
	}

	@Override
	public boolean hurtServer(ServerLevel world, DamageSource source, float amount) {
		if (!this.isValidAttackerDamage(source)) {
			amount /= 2;
		}

		return super.hurtServer(world, source, amount);
	}

	@Override
	public void knockback(double power, double xd, double zd, DamageSource source, float damage) {
		if (!this.isValidAttackerDamage(source)) {
			power /= 5;
		}

		super.knockback(power, xd, zd, source, damage);
	}

	public float getSize() {
		return this.entityData.get(DATA_SIZE);
	}

	@Override
	public void onSyncedDataUpdated(EntityDataAccessor<?> accessor) {
		super.onSyncedDataUpdated(accessor);

		if (DATA_SIZE.equals(accessor)) {
			this.refreshDimensions();
		}
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.ATTACK:
				this.stopAnimations(this.attackAnimations);
				this.playRandomAnimation(this.attackAnimations);
				break;
			case ModEntityStatuses.STOP_ATTACK:
				this.stopAnimations(this.attackAnimations);
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	@Override
	protected EntityDimensions getDefaultDimensions(Pose pose) {
		float size = this.entityData.get(DATA_SIZE);

		return super.getDefaultDimensions(pose).scale(size);
	}

	protected void updateSize() {
		float size = 1;
		for (ItemStack itemStack : inventory.getItems()) {
			if (!itemStack.is(Items.AIR)) {
				size += 0.2f * itemStack.getCount();
			}
		}
		
		this.updateHealth();
		this.entityData.set(DATA_SIZE, size);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		this.writeInventoryToTag(output);
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		this.readInventoryFromTag(input);
		this.updateSize();
	}

	@Override
	protected void tickDeath() {
		// Without boolean droppedInventory, eaten items will be doubled.
		boolean droppedInventory = false;
		if (!droppedInventory) {
			double x = this.getX();
			double y = this.getY();
			double z = this.getZ();

			for (ItemStack itemStack : this.inventory) {
				if (itemStack.isEmpty()) {
					continue;
				}

				ItemEntity itemEntity = new ItemEntity(this.level(), x, y, z, itemStack.copy());

				level().addFreshEntity(itemEntity);
				itemStack.setCount(0);
			}

			droppedInventory = true;
		}

		super.tickDeath();
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.addGoal(0, new ApproachCollectItemsGoal<>(this, 1.4f));
	}

	@Override
	protected void initTargets() {
	    super.initTargets();

		this.targetSelector.addGoal(2, new NearestPlayerTargetGoal(this, 32));
		this.targetSelector.addGoal(
			3, new ModNearestEntityTargetGoal<AgeableMob>(this, 32, AgeableMob.class)
		);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(DATA_SIZE, 1.0f);
	}

	protected boolean isValidAttackerDamage(DamageSource source) {
		if (source.getEntity() instanceof LivingEntity attacker) {
			Item mainHandItem = attacker.getMainHandItem().getItem();

			return Arrays.asList(this.defenseBypassingItems).contains(mainHandItem);
		}

		return false;
	}

	protected void updateHealth() {
		if (this.level().isClientSide()) {
			return;
		}

		// HACK: Keep in sync baseHealth with Attributes.MAX_HEALTH
		double baseHealth = 25;
		double healthMultiplier = (this.inventory.isEmpty()) ? 1 : 1.2;
		double newHealth = (this.inventory.isEmpty()) ?
			this.getHealth() : baseHealth * this.getSize() * healthMultiplier;

		this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(newHealth);
		this.setHealth((float) newHealth);
	}
}
