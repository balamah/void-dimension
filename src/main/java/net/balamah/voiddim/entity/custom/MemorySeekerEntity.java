package net.balamah.voiddim.entity.custom;

import org.jspecify.annotations.Nullable;

import net.balamah.voiddim.custom.trading.BookItemCost;
import net.balamah.voiddim.custom.trading.BookMerchantOffer;
import net.balamah.voiddim.entity.custom.base.CorruptedNeuteralEntity;
import net.balamah.voiddim.item.ModBooks;
import net.balamah.voiddim.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Entity;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// TODO: Implement entity MemorySeekerEntity
public class MemorySeekerEntity extends CorruptedNeuteralEntity implements Merchant {
    public final AnimationState walkAnimationState = new AnimationState();
    public final AnimationState attack1AnimationState = new AnimationState();
    public final AnimationState attack2AnimationState = new AnimationState();

	protected @Nullable Player tradingPlayer;
	protected final Map<UUID, MerchantOffers> playerOffers = new HashMap<>();
	protected int villagerXp;

	public MemorySeekerEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
			.add(Attributes.FOLLOW_RANGE, 32)
			.add(Attributes.MOVEMENT_SPEED, 0.2F)
			.add(Attributes.ATTACK_DAMAGE, 1.0F)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.MAX_HEALTH, 5);
	}

	@Override
	public void setTradingPlayer(@Nullable Player player) {
		this.tradingPlayer = player;
	}

	@Override
	public @Nullable Player getTradingPlayer() {
		return this.tradingPlayer;
	}

	@Override
	public MerchantOffers getOffers() {
		if (this.tradingPlayer == null) {
			return this.createOffers();
		}

		return this.playerOffers.computeIfAbsent(
			this.tradingPlayer.getUUID(), uuid -> this.createOffers()
		);
	}

	// TODO: Implement offers
	protected MerchantOffers createOffers() {
		MerchantOffers offers = new MerchantOffers();
		offers.add(
			new BookMerchantOffer(
				new BookItemCost(ModBooks.TEST_DIARY),
				Optional.empty(),
				new ItemStack(ModItems.VOID_INGOT),
				0,
				15,
				12,
				0.05F
			)
		);
		return offers;
	}

	@Override
	public void overrideOffers(MerchantOffers offers) {
		if (this.tradingPlayer != null) {
			this.playerOffers.put(this.tradingPlayer.getUUID(), offers);
		}
	}

	@Override
	public void notifyTrade(MerchantOffer offer) {
		offer.increaseUses();
		this.rewardPlayer(offer);
		this.ambientSoundTime = -this.getAmbientSoundInterval();
		this.villagerXp += offer.getXp();
	}

	@Override
	public void notifyTradeUpdated(ItemStack itemStack) {
		this.playSound(this.getNotifyTradeSound(), this.getSoundVolume(), this.getVoicePitch());
	}

	@Override
	public int getVillagerXp() {
		return this.villagerXp;
	}

	@Override
	public void overrideXp(int xp) {
		this.villagerXp = xp;
	}

	@Override
	public boolean showProgressBar() {
		return false;
	}

	// TODO: Change trading sound
	@Override
	public SoundEvent getNotifyTradeSound() {
		return SoundEvents.VILLAGER_YES;
	}

	@Override
	public boolean isClientSide() {
		return this.level().isClientSide();
	}

	@Override
	public boolean stillValid(Player player) {
		return this.isAlive() && 
			this.tradingPlayer == player && 
			player.distanceToSqr(this) <= 8.0;
	}

	@Override
	public void tick() {
		super.tick();

		if (this.getTradingPlayer() != null) {
			this.getNavigation().stop();
		}
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		if (this.isAggressive() || this.getTarget() != null) {
			return InteractionResult.PASS;
		}

		if (!this.level().isClientSide() && player instanceof ServerPlayer serverPlayer) {
			this.setTradingPlayer(player);
			this.openTradingScreen(
				serverPlayer, Component.translatable("entity.void-dimension.memory_seeker"), 1
			);
		}

		return InteractionResult.SUCCESS;
	}

	protected void rewardPlayer(MerchantOffer offer) {
		Level level = this.level();
		int xpReward = offer.getXp() + this.random.nextInt(20, 35);
		Entity xpOrb = new ExperienceOrb(
			level, this.getX(), this.getY() + 0.5, this.getZ(), xpReward
		);

		level.addFreshEntity(xpOrb);
	}
}
