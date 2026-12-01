package net.balamah.voiddim.entity.custom;

import java.util.Arrays;

import net.balamah.voiddim.entity.custom.ai.goal.ApproachCollectItemsGoal;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.balamah.voiddim.interfaces.ItemCollector;
import net.balamah.voiddim.item.ModItems;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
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

// TODO: Implement entity ObsidianGluttonEntity
public class ObsidianGluttonEntity extends CorruptedHostileEntity
	implements ItemCollector, InventoryCarrier
{

	public final AnimationState idleAnimationState = new AnimationState();
	public final AnimationState attack1AnimationState = new AnimationState();
	public final AnimationState attack2AnimationState = new AnimationState();

	protected final SimpleContainer inventory = new SimpleContainer(18);

	protected final Item[] defenseBypassingItems = {
		Items.DIAMOND_PICKAXE, Items.NETHERITE_PICKAXE, ModItems.VOID_PICKAXE
	};

	private static final EntityDataAccessor<Float> DATA_SIZE =
		SynchedEntityData.defineId(ObsidianGluttonEntity.class, EntityDataSerializers.FLOAT);

	public SimpleContainer getInventory() {
		return this.inventory;
	}

	public ObsidianGluttonEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 32)
			.add(Attributes.MOVEMENT_SPEED, 0.2F)
			.add(Attributes.ATTACK_DAMAGE, 1.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 35);
	}

	@Override
	public boolean canCollectItem(ItemEntity itemEntity) {
		return !itemEntity.hasPickUpDelay() && this.inventory.canAddItem(itemEntity.getItem());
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

	@Override
	public boolean canPickUpLoot() {
		return false;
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
	protected void registerGoals() {
		super.registerGoals();

		this.goalSelector.addGoal(2, new ApproachCollectItemsGoal<>(this, 2f));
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
}
